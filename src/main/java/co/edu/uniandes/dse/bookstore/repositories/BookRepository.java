/*
MIT License

Copyright (c) 2021 Universidad de los Andes - ISIS2603

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
*/

package co.edu.uniandes.dse.bookstore.repositories;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.edu.uniandes.dse.bookstore.entities.BookEntity;

/**
 * Interface that persists a book
 *
 * @author ISIS2603
 *
 */
@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long> {
	List<BookEntity> findByIsbn(String isbn);

	/**
	 * Find books by name containing the given text (case insensitive)
	 * @param name The name to search for
	 * @return List of books matching the name
	 */
	List<BookEntity> findByNameContainingIgnoreCase(String name);

	/**
	 * Find books by author name containing the given text (case insensitive)
	 * @param authorName The author name to search for
	 * @return List of books whose authors match the name
	 */
	@Query("SELECT DISTINCT b FROM BookEntity b JOIN b.authors a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :authorName, '%'))")
	List<BookEntity> findByAuthorNameContaining(@Param("authorName") String authorName);

	/**
	 * Find books by both book name and author name (case insensitive)
	 * @param bookName The book name to search for
	 * @param authorName The author name to search for
	 * @return List of books matching both criteria
	 */
	@Query("SELECT DISTINCT b FROM BookEntity b JOIN b.authors a WHERE LOWER(b.name) LIKE LOWER(CONCAT('%', :bookName, '%')) AND LOWER(a.name) LIKE LOWER(CONCAT('%', :authorName, '%'))")
	List<BookEntity> findByNameAndAuthorNameContaining(@Param("bookName") String bookName, @Param("authorName") String authorName);

	/**
	 * Find books published between two dates
	 * @param startDate Start date of the range
	 * @param endDate End date of the range
	 * @return List of books published in the date range
	 */
	@Query("SELECT b FROM BookEntity b WHERE b.publishingDate BETWEEN :startDate AND :endDate")
	List<BookEntity> findByPublishingDateBetween(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
}
