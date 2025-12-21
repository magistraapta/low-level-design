package model

type User struct {
	Name          string
	Email         string
	IsMember      bool
	BorrowedBooks map[string]*Book
}

func NewUser(name string, email string) *User {
	return &User{
		Name:          name,
		Email:         email,
		IsMember:      false,
		BorrowedBooks: make(map[string]*Book),
	}
}

func (u *User) BorrowBook(book *Book) {
	u.BorrowedBooks[book.ISBN] = book
}

func (u *User) ReturnBook(book *Book) {
	delete(u.BorrowedBooks, book.ISBN)
}

func (u *User) GetBorrowedBooks() []*Book {
	books := make([]*Book, 0, len(u.BorrowedBooks))

	for _, book := range u.BorrowedBooks {
		books = append(books, book)
	}

	return books
}
