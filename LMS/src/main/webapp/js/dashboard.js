
document.addEventListener('DOMContentLoaded', () => {

    // --- 1. Get references to all necessary HTML elements ---
    const sections = {
        borrow: document.getElementById('borrow-records-section'),
        students: document.getElementById('all-students-section'),
        books: document.getElementById('all-books-section'),
        addStudent: document.getElementById('add-student-section'),
        addBook: document.getElementById('add-book-section')
    };

    const navButtons = {
        borrow: document.getElementById('show-borrow-records-btn'),
        students: document.getElementById('show-all-students-btn'),
        books: document.getElementById('show-all-books-btn'),
        addStudent: document.getElementById('show-add-student-btn'),
        addBook: document.getElementById('show-add-book-btn')
    };

    const tableBodies = {
        borrow: document.getElementById('borrow-records-table-body'),
        students: document.getElementById('all-students-table-body'),
        books: document.getElementById('all-books-table-body')
    };

    // --- 2. UI and Navigation Functions ---

    /**
     * Hides all content sections and shows the one specified by the key.
     * Also updates the active state of the corresponding navigation button.
     * @param {string} keyToShow - The key for the section/button to activate ('borrow', 'students', etc.)
     */
    function switchView(keyToShow) {
        // Hide all sections and deactivate all buttons
        Object.keys(sections).forEach(key => {
            sections[key].style.display = 'none';
            navButtons[key].classList.remove('active');
        });

        // Show the target section and activate the button
        sections[keyToShow].style.display = 'block';
        navButtons[keyToShow].classList.add('active');
    }

    // --- 3. Data Fetching and Rendering Functions ---

    /**
     * Fetches borrow records from the '/borrow' servlet and populates the table.
     */
    async function fetchAndDisplayBorrowRecords() {
        try {
            const response = await fetch('borrow'); // GET request to BorrowServlet
            if (!response.ok) {
                throw new Error(`HTTP error! Status: ${response.status}`);
            }
            const records = await response.json();

            tableBodies.borrow.innerHTML = ''; // Clear existing data

            if (records.length === 0) {
                tableBodies.borrow.innerHTML = '<tr><td colspan="7">No borrow records found.</td></tr>';
                return;
            }

            records.forEach(record => {
                const row = document.createElement('tr');
                // The JSON keys here depend on the fields in your 'Borrow.java' model.
                // We assume they are named logically like studentName, bookTitle, etc.
                row.innerHTML = `
                    <td>${record.studentName || 'N/A'}</td>
                    <td>${record.bookTitle || 'N/A'}</td>
                    <td>${record.borrowDate ? new Date(record.borrowDate).toLocaleDateString() : 'N/A'}</td>
                    <td>${record.returnDate ? new Date(record.returnDate).toLocaleDateString() : 'N/A'}</td>
                    <td>${record.status || 'N/A'}</td>
                    <td>${record.fineAmount != null ? `₹${record.fineAmount.toFixed(2)}` : 'N/A'}</td>
                    <td>${record.finePaid ? 'Yes' : 'No'}</td>
                `;
                tableBodies.borrow.appendChild(row);
            });

        } catch (error) {
            console.error('Failed to fetch borrow records:', error);
            tableBodies.borrow.innerHTML = '<tr><td colspan="7">Error loading records. Please check the console.</td></tr>';
        }
    }

    /**
     * Fetches student data from the '/students' servlet and populates the table.
     */
    async function fetchAndDisplayStudents() {
        try {
            const response = await fetch('students'); // GET request to StudentServlet
            if (!response.ok) {
                throw new Error(`HTTP error! Status: ${response.status}`);
            }
            const students = await response.json();

            tableBodies.students.innerHTML = ''; // Clear existing data

            if (students.length === 0) {
                tableBodies.students.innerHTML = '<tr><td colspan="5">No students found.</td></tr>';
                return;
            }

            students.forEach(student => {
                const row = document.createElement('tr');
                // These keys match the fields in 'Student.java'
                row.innerHTML = `
                    <td>${student.rollNo || 'N/A'}</td>
                    <td>${student.name || 'N/A'}</td>
                    <td>${student.email || 'N/A'}</td>
                    <td>${student.department || 'N/A'}</td>
                    <td>${student.address || 'N/A'}</td>
                `;
                tableBodies.students.appendChild(row);
            });

        } catch (error) {
            console.error('Failed to fetch students:', error);
            tableBodies.students.innerHTML = '<tr><td colspan="5">Error loading student data. Please check the console.</td></tr>';
        }
    }

    // --- 3.1 fetch and displays books data...

    async function fetchAndDisplayBooks() {
            try {
                const response = await fetch('books'); // GET request to StudentServlet
                if (!response.ok) {
                    throw new Error(`HTTP error! Status: ${response.status}`);
                }
                const books = await response.json();

                tableBodies.books.innerHTML = ''; // Clear existing data

                if (books.length === 0) {
                    tableBodies.books.innerHTML = '<tr><td colspan="5">No books found.</td></tr>';
                    return;
                }

                books.forEach(book => {
                    const row = document.createElement('tr');
                    // These keys match the fields in 'Student.java'
                    row.innerHTML = `
                        <td>${book.title || 'N/A'}</td>
                        <td>${book.authors || 'N/A'}</td>
                        <td>${book.publisherName || 'N/A'}</td>
                        <td>${book.category || 'N/A'}</td>
                        <td>${book.copies || 'N/A'}</td>
                    `;
                    tableBodies.books.appendChild(row);
                });

            } catch (error) {
                  console.error('Failed to fetch books:', error);
                  tableBodies.books.innerHTML = '<tr><td colspan="5">Error loading books data. Please check the console.</td></tr>';
              }
        }
    
    // --- 4. Handle URL Parameters for User Feedback ---
    
    /**
     * Checks the URL for query parameters (e.g., after a form submission)
     * and displays an appropriate alert message to the user.
     */
    function handleUrlFeedback() {
        const urlParams = new URLSearchParams(window.location.search);
        let feedbackMessage = '';

        if (urlParams.has('studentAdded')) {
            feedbackMessage = urlParams.get('studentAdded') === 'true'
                ? 'Student added successfully! 🎉'
                : 'Failed to add student. Please check the details and try again.';
        } else if (urlParams.has('bookAdded')) {
            feedbackMessage = urlParams.get('bookAdded') === 'true'
                ? 'Book added successfully! 📚'
                : 'Failed to add book. Please check the details and try again.';
        } else if (urlParams.has('error')) {
            const error = urlParams.get('error');
            if (error === 'invalidDate') {
                feedbackMessage = 'Error: The birthdate format was invalid.';
            } else if (error === 'missingFields') {
                feedbackMessage = 'Error: Name and Roll No. are required fields.';
            }
        }

        if (feedbackMessage) {
            alert(feedbackMessage);
            window.history.replaceState({}, document.title, window.location.pathname);
        }
    }


    // --- 5. Initial Setup and Event Listeners ---

    /**
     * Initializes the dashboard by setting up event listeners and loading the default view.
     */
    function initializeDashboard() {
        // Check for feedback messages from server redirects
        handleUrlFeedback();
        
        //navigation button click events
        navButtons.borrow.addEventListener('click', () => {
            switchView('borrow');
            fetchAndDisplayBorrowRecords();
        });

        navButtons.students.addEventListener('click', () => {
            switchView('students');
            fetchAndDisplayStudents();
        });

        navButtons.books.addEventListener('click', () => {
                switchView('books');
                fetchAndDisplayBooks();
        });

        navButtons.addStudent.addEventListener('click', () => switchView('addStudent'));
        navButtons.addBook.addEventListener('click', () => switchView('addBook'));
        
        // Load the default view on page load
        switchView('borrow');
        fetchAndDisplayBorrowRecords();
    }

    // Run the initialization function
    initializeDashboard();
});
