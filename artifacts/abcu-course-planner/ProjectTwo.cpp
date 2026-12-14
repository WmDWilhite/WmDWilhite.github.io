// ProjectTwo.cpp
// ABCU Course Planner - Hash Table Implementation
// William Wilhite - CS-300

#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <list>
#include <algorithm>
#include <string>
#include <direct.h>   // needed for _getcwd()
#include <chrono> // needed for timing



using namespace std;

// Course Structure

struct Course {
    string courseNumber;
    string courseName;
    vector<string> prerequisites;
};


// Binary Search Tree Node Structure

struct BSTNode {
    Course course;
    BSTNode* left;
    BSTNode* right;

    BSTNode(const Course& newCourse) {
        course = newCourse;
        left = nullptr;
        right = nullptr;
    }
};



// Hash Table Structure

struct HashTable {
    int tableSize;
    vector<list<Course>> table;
};


// Helper: Trim whitespace

string trim(const string& str) {
    size_t start = str.find_first_not_of(" \t\r\n");
    if (start == string::npos) return "";
    size_t end = str.find_last_not_of(" \t\r\n");
    return str.substr(start, end - start + 1);
}


// Hash Function

int hashFunction(const string& courseNumber, int tableSize) {
    int sum = 0;
    for (char ch : courseNumber) {
        sum += static_cast<int>(ch);
    }
    return sum % tableSize;
}

// Insert a course into the hash table.
// Use separate chaining to handle hash collisions.

void insertCourse(HashTable& hashTable, const Course& course) {
    int index = hashFunction(course.courseNumber, hashTable.tableSize);
    hashTable.table[index].push_back(course);
}

// Insert courses into the binary search tree.
// Organize nodes by course number to support searching.

BSTNode* insertBST(BSTNode* root, const Course& course) {
    
    //create a new node for empty positions
    if (root == nullptr) {
        return new BSTNode(course);
    }

    //insert smaller course numbers to left
    if (course.courseNumber < root->course.courseNumber) {
        root->left = insertBST(root->left, course);
    }

    //insert larger course numbers to the right
    else if (course.courseNumber > root->course.courseNumber) {
        root->right = insertBST(root->right, course);
    }

    return root;
}
// Delete the Binary Search Tree and free allocated memory

void deleteBST(BSTNode* root) {

    if (root == nullptr) {
        return;
    }

    // Delete the left subtree
    deleteBST(root->left);

    // Delete the right subtree
    deleteBST(root->right);

    // Delete the current node
    delete root;
}

// Load course records from a CSV file.
// Validate required fields and reject duplicate course numbers.

bool loadCourses(const string& filename, vector<Course>& rawCourses) {

    rawCourses.clear();

    ifstream file(filename);

    if (!file.is_open()) {
        cout << "Error: Could not open file "
            << filename << endl;
        return false;
    }

    string line;
    int lineNumber = 0;

    while (getline(file, line)) {

        lineNumber++;

        //skip completely blank lines
        if (trim(line).empty()) {
            continue;
        }

        stringstream ss(line);
        string token;
        vector<string> tokens;

        while (getline(ss, token, ',')) {
            tokens.push_back(trim(token));
        }

        //validate required course info
        if (tokens.size() < 2 ||
            tokens[0].empty() ||
            tokens[1].empty()) {

            cout << "Error: Invalid course record on line "
                << lineNumber << "." << endl;

            rawCourses.clear();
            file.close();
            return false;
        }

        //check for duplicate course numbers
        for (const Course& existingCourse : rawCourses) {
            if (existingCourse.courseNumber == tokens[0]) {
                cout << "Error: Duplicate course number "
                    << tokens[0]
                    << " found on line "
                    << lineNumber << "." << endl;

                rawCourses.clear();
                file.close();
                return false;
            }
        }


        Course c;
        c.courseNumber = tokens[0];
        c.courseName = tokens[1];

        //load the prerequisites

        for (size_t i = 2; i < tokens.size(); ++i) {
            if (!tokens[i].empty()) {
                c.prerequisites.push_back(tokens[i]);
            }
        }

        rawCourses.push_back(c);
    }

    file.close();

    //check whether any valid courses were found
    if (rawCourses.empty()) {
        cout << "Error: No valid course records." << endl;
        return false;
    }

    return true;
}




// Validate prerequisite relationships before loading course data.
// Identify missing prerequisites and courses that reference themselves.
bool validatePrerequisites(const vector<Course>& rawCourses) {

    bool valid = true;

    for (const auto& course : rawCourses) {

        for (const auto& prereq : course.prerequisites) {

            // Check whether a course lists itself as a prerequisite
            if (course.courseNumber == prereq) {

                cout << "Error: Course "
                    << course.courseNumber
                    << " cannot be its own prerequisite."
                    << endl;

                valid = false;
                continue;
            }

            // Check whether the prerequisite exists
            bool found = false;

            for (const auto& c : rawCourses) {

                if (c.courseNumber == prereq) {
                    found = true;
                    break;
                }
            }

            if (!found) {

                cout << "Error: Prerequisite "
                    << prereq
                    << " for course "
                    << course.courseNumber
                    << " does not exist."
                    << endl;

                valid = false;
            }
        }
    }

    return valid;
}



// Build Hash Table

void buildHashTable(const vector<Course>& rawCourses, HashTable& hashTable) {
    for (const auto& course : rawCourses) {
        insertCourse(hashTable, course);
    }
}


// Search for a Course

Course* searchCourse(HashTable& hashTable, const string& courseNumber) {
    int index = hashFunction(courseNumber, hashTable.tableSize);
    for (auto& course : hashTable.table[index]) {
        if (course.courseNumber == courseNumber) {
            return &course;
        }
    }
    return nullptr;
}

// Measure average hash table search time across five test rounds.
// Repeat searches to evaluate lookup performance.

double measureHashTableSearch(
    HashTable& hashTable,
    const string& courseNumber,
    int repetitions) {

    const int rounds = 5;
    double totalAverage = 0.0;

    for (int round = 0; round < rounds; ++round) {

        Course* volatile resultSink = nullptr;

        auto startTime = chrono::high_resolution_clock::now();

        for (int i = 0; i < repetitions; ++i) {
            resultSink = searchCourse(hashTable, courseNumber);
        }

        auto endTime = chrono::high_resolution_clock::now();

        if (resultSink == nullptr) {
            return 0.0;
        }

        chrono::duration<double, nano> elapsedTime =
            endTime - startTime;

        totalAverage += elapsedTime.count() / repetitions;
    }

    return totalAverage / rounds;
}


// Search for a Course in the Binary Search Tree

Course* searchBST(BSTNode* root, const string& courseNumber) {

    // Course was not found
    if (root == nullptr) {
        return nullptr;
    }

    // Course was found
    if (root->course.courseNumber == courseNumber) {
        return &root->course;
    }

    // Search left if the course number is smaller
    if (courseNumber < root->course.courseNumber) {
        return searchBST(root->left, courseNumber);
    }

    // Search right if the course number is larger
    return searchBST(root->right, courseNumber);
}

// Measure average BST search time across five test rounds.
// Use the same number of searches for comparison.
double measureBSTSearch(
    BSTNode* root,
    const string& courseNumber,
    int repetitions) {

    const int rounds = 5;
    double totalAverage = 0.0;

    for (int round = 0; round < rounds; ++round) {

        Course* volatile resultSink = nullptr;

        auto startTime = chrono::high_resolution_clock::now();

        for (int i = 0; i < repetitions; ++i) {
            resultSink = searchBST(root, courseNumber);
        }

        auto endTime = chrono::high_resolution_clock::now();

        // Make certain the search result was retained
        if (resultSink == nullptr) {
            return 0.0;
        }

        chrono::duration<double, nano> elapsedTime =
            endTime - startTime;

        totalAverage += elapsedTime.count() / repetitions;
    }

    return totalAverage / rounds;
}


// Print Course Information

void printCourseInfo(HashTable& hashTable, const string& courseNumber) {
    Course* course = searchCourse(hashTable, courseNumber);

    if (course == nullptr) {
        cout << "Course not found." << endl;
        return;
    }

    cout << course->courseNumber << ", " << course->courseName << endl;

    if (course->prerequisites.empty()) {
        cout << "Prerequisites: None" << endl;
    }
    else {
        cout << "Prerequisites: ";
        for (size_t i = 0; i < course->prerequisites.size(); ++i) {
            cout << course->prerequisites[i];
            if (i < course->prerequisites.size() - 1) {
                cout << ", ";
            }
        }
        cout << endl;
    }
}


// Print All Courses (Sorted)

void printAllCourses(HashTable& hashTable) {
    vector<string> keys;

    for (int i = 0; i < hashTable.tableSize; ++i) {
        for (const auto& course : hashTable.table[i]) {
            keys.push_back(course.courseNumber);
        }
    }

    sort(keys.begin(), keys.end());

    cout << "Here is a sample schedule:" << endl;

    for (const auto& key : keys) {
        Course* c = searchCourse(hashTable, key);
        if (c != nullptr) {
            cout << c->courseNumber << ", " << c->courseName << endl;
        }
    }
}


// Convert string to uppercase

void toUpperCase(string& s) {
    for (char& c : s) {
        c = static_cast<char>(toupper(static_cast<unsigned char>(c)));
    }
}


// Main Menu

int main() {
    HashTable hashTable;
    hashTable.tableSize = 10;
    hashTable.table = vector<list<Course>>(hashTable.tableSize);

    //initialize the BST function
    BSTNode* bstRoot = nullptr;

    vector<Course> rawCourses;
    bool dataLoaded = false;

    int choice = 0;

    cout << "Welcome to the course planner." << endl;

    while (choice != 9) {
        cout << "1. Load Data Structure." << endl;
        cout << "2. Print Course List." << endl;
        cout << "3. Print Course." << endl;
        cout << "9. Exit" << endl;
        cout << "What would you like to do? ";

        cin >> choice;

        if (cin.fail()) {
            cin.clear();
            cin.ignore(1000, '\n');
            cout << "Invalid input." << endl;
            continue;
        }



        if (choice == 1) {

            string filename;

            cout << "Enter file name: ";
            cin >> filename;

            vector<Course> newCourses;

            if (loadCourses(filename, newCourses)) {

                if (validatePrerequisites(newCourses)) {


                    rawCourses = newCourses;

                    // Clear the existing hash table
                    hashTable.table.assign(
                        hashTable.tableSize, list<Course>()
                    );

                    // Clear the existing Binary Search Tree
                    // before loading new courses
                    deleteBST(bstRoot);
                    bstRoot = nullptr;

                    // Build both data structures
                    buildHashTable(rawCourses, hashTable);

                    for (const auto& course : rawCourses) {
                        bstRoot = insertBST(bstRoot, course);
                    }


                    dataLoaded = true;

                    cout << "Data loaded successfully." << endl;
                }
                else {
                    cout << "Data was not loaded because prerequisite validation failed."
                        << endl;
                }
            }
            else {
                cout << "Data was not loaded." << endl;
            }
        }

        else if (choice == 2) {
            if (!dataLoaded) {
                cout << "No data loaded." << endl;
            }
            else {
                printAllCourses(hashTable);
            }
        }
        else if (choice == 3) {
            if (!dataLoaded) {
                cout << "No data loaded." << endl;
            }
            else {
                string courseNum;

                cout << "What course do you want to know about? ";
                cin >> courseNum;

                toUpperCase(courseNum);

                printCourseInfo(hashTable, courseNum);

                //cout << "DEBUG: Reached BST search section." << endl;

                // Test Binary Search Tree search
                Course* bstResult = searchBST(bstRoot, courseNum);

                if (bstResult != nullptr) {
                    cout << "BST Search: Found "
                        << bstResult->courseNumber
                        << ", " << bstResult->courseName << endl;
                }
                else {
                    cout << "BST Search: Course not found." << endl;
                }
                //compare hash table and BST search Performance
                const int repetitions = 10000000;

                double hashTableTime = measureHashTableSearch(
                    hashTable, courseNum, repetitions);

                double bstTime = measureBSTSearch(
                    bstRoot, courseNum, repetitions);

                cout << endl;
                cout << "Search Performance Comparison ("
                    << repetitions << " searches):" << endl;

                cout << "Hash Table Average Search Time: "
                    << hashTableTime << " nanoseconds" << endl;

                cout << "BST Average Search Time: "
                    << bstTime << " nanoseconds" << endl;
            }
        }
        else if (choice == 9) {
            cout << "Thank you for using the course planner!" << endl;
        }
        else {
            cout << choice << " is not a valid option." << endl;
        }
    }

    //free BST before closing
    deleteBST(bstRoot);

    return 0;
  }
