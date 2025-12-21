package model

import "fmt"

type Book struct {
	Title           string
	Author          string
	ISBN            string
	PublicationYear int
	Available       bool
}

func NewBook(title string, author string, isbn string, publicationYear int) *Book {
	return &Book{
		Title:           title,
		Author:          author,
		ISBN:            isbn,
		PublicationYear: publicationYear,
		Available:       true,
	}
}

func (b *Book) IsAvailable() bool {
	return b.Available
}

func (b *Book) SetAvailable(available bool) {
	b.Available = available
}

func (b *Book) String() string {
	status := "Available"
	if !b.Available {
		status = "Not Available"
	}
	return fmt.Sprintf("Book{Title: %s, Author: %s, ISBN: %s, Year: %d, Status: %s}",
		b.Title, b.Author, b.ISBN, b.PublicationYear, status)
}
