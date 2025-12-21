package main

import (
	"fmt"
	"library-management/model"
)

type LibraryManager struct {
	books map[string]*model.Book
	users map[string]*model.User
}

func NewLibraryManager() *LibraryManager {
	return &LibraryManager{
		books: make(map[string]*model.Book),
		users: make(map[string]*model.User),
	}
}

func (lm *LibraryManager) AddBook(book *model.Book) {
	lm.books[book.ISBN] = book
	fmt.Println("Book added successfully")
}

func (lm *LibraryManager) RemoveBook(isbn string) {
	if _, ok := lm.books[isbn]; !ok {
		fmt.Println("Book not found")
		return
	}
	delete(lm.books, isbn)
	fmt.Println("Book removed successfully")
}

func (lm *LibraryManager) RegisterUser(name string, email string) {
	user := model.NewUser(name, email)
	lm.users[user.Email] = user
	fmt.Println("User registered successfully")
}

func (lm *LibraryManager) UnregisterUser(email string) {
	if _, ok := lm.users[email]; !ok {
		fmt.Println("User not found")
		return
	}
	delete(lm.users, email)
	fmt.Println("User unregistered successfully")
}

func (lm *LibraryManager) BorrowBook(email string, isbn string) error {
	user, ok := lm.users[email]
	if !ok {
		return fmt.Errorf("user not found")
	}
	book, ok := lm.books[isbn]
	if !ok {
		return fmt.Errorf("book not found")
	}
	user.BorrowBook(book)
	book.SetAvailable(false)
	fmt.Printf("Book %s borrowed by %s\n", book.Title, user.Name)
	return nil
}

func (lm *LibraryManager) ReturnBook(email string, isbn string) error {
	user, ok := lm.users[email]
	if !ok {
		return fmt.Errorf("user not found")
	}
	book, ok := lm.books[isbn]
	if !ok {
		return fmt.Errorf("book not found")
	}
	user.ReturnBook(book)
	book.SetAvailable(true)
	fmt.Printf("Book %s returned by %s\n", book.Title, user.Name)
	return nil
}

func (lm *LibraryManager) GetBorrowedBooks(email string) []*model.Book {
	user, ok := lm.users[email]
	if !ok {
		return nil
	}
	return user.GetBorrowedBooks()
}

func (lm *LibraryManager) GetAllBooks() []*model.Book {
	books := make([]*model.Book, 0, len(lm.books))
	for _, book := range lm.books {
		books = append(books, book)
	}
	return books
}

func main() {
	libraryManager := NewLibraryManager()
	book := model.NewBook("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", 1925)

	fmt.Println("adding book to library")
	libraryManager.AddBook(book)

	user := model.NewUser("John Doe", "john.doe@example.com")
	libraryManager.RegisterUser(user.Name, user.Email)

	fmt.Println("borrowing book")
	libraryManager.BorrowBook(user.Email, book.ISBN)

	fmt.Println("getting borrowed books")
	borrowedBooks := libraryManager.GetBorrowedBooks(user.Email)
	for _, book := range borrowedBooks {
		fmt.Println(book)
	}

	fmt.Println("returning book")
	libraryManager.ReturnBook(user.Email, book.ISBN)
}
