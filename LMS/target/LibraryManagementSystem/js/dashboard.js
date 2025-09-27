document.addEventListener('DOMContentLoaded', function() {
    const sections = {
        borrowRecords: document.getElementById('borrow-records-section'),
        addStudent: document.getElementById('add-student-section'),
        addBook: document.getElementById('add-book-section')
    };

    const navButtons = {
        borrowRecords: document.getElementById('show-borrow-records-btn'),
        addStudent: document.getElementById('show-add-student-btn'),
        addBook: document.getElementById('show-add-book-btn')
    };

    function showSection(sectionName) {
        Object.values(sections).forEach(section => {
            if (section) section.style.display = 'none';
        });
        Object.values(navButtons).forEach(button => {
            if (button) button.classList.remove('active');
        });

        if (sections[sectionName]) sections[sectionName].style.display = 'block';
        if (navButtons[sectionName]) navButtons[sectionName].classList.add('active');
    }

    Object.keys(navButtons).forEach(key => {
        if (navButtons[key]) {
            navButtons[key].addEventListener('click', () => showSection(key));
        }
    });

    // --- Placeholder Functions for Backend Interaction ---

    function fetchBorrowRecords() {
        console.log("Fetching borrow records from the backend...");
        const tableBody = document.getElementById('borrow-records-table-body');
        if (tableBody) {
            // Dummy data matching the final schema
            tableBody.innerHTML = `
                <tr>
                    <td>Shrinidhi Upadhye</td>
                    <td>Database System Concepts</td>
                    <td>2025-09-20</td>
                    <td>---</td>
                    <td class="status-borrowed">Borrowed</td>
                    <td>--</td>
                    <td>Unpaid</td>
                </tr>
                 <tr>
                    <td>Viru Sahasrabuddhe</td>
                    <td>The Catcher in the Rye</td>
                    <td>2025-08-15</td>
                    <td>2025-09-10</td>
                    <td class="status-returned">Returned</td>
                    <td>$0.00</td>
                    <td>Paid</td>
                </tr>
                <tr>
                      <td>Narendra Modi</td>
                      <td>The Vote Thief</td>
                      <td>2025-08-15</td>
                      <td>2025-09-10</td>
                      <td class="status-returned">Returned</td>
                      <td>$80.00</td>
                      <td>Paid</td>
                      </tr>
            `;
        }
    }

    function handleAddStudent(event) {
        event.preventDefault();
        const student = {
            name: document.getElementById('student-name').value,
            rollNo: document.getElementById('student-rollno').value,
            email: document.getElementById('student-email').value,
            department: document.getElementById('student-department').value,
            birthdate: document.getElementById('student-birthdate').value,
            address: document.getElementById('student-address').value
        };
        console.log('Adding student:', student);
        alert(`Student "${student.name}" added (simulation).`);
        event.target.reset();
    }

    function handleAddBook(event) {
        event.preventDefault();
        const book = {
            title: document.getElementById('book-title').value,
            author: document.getElementById('book-author').value,
            category: document.getElementById('book-category').value,
            publisher: document.getElementById('book-publisher').value,
            copies: document.getElementById('book-copies').value
        };
        console.log('Adding book:', book);
        alert(`Book "${book.title}" added (simulation).`);
        event.target.reset();
    }

    document.getElementById('add-student-form')?.addEventListener('submit', handleAddStudent);
    document.getElementById('add-book-form')?.addEventListener('submit', handleAddBook);

    // Initial setup
    showSection('borrowRecords');
    fetchBorrowRecords();
});

