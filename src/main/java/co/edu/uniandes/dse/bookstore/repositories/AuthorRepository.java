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

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.edu.uniandes.dse.bookstore.entities.AuthorEntity;


/**
 * Interface that persists an author
 *
 * @author ISIS2603
 *
 */
@Repository
public interface AuthorRepository extends JpaRepository<AuthorEntity, Long> {

	/**
	 * Find authors with a prize count between min and max (inclusive)
	 * @param minPrizes Minimum number of prizes
	 * @param maxPrizes Maximum number of prizes
	 * @return List of authors with prize count in the specified range
	 */
	@Query("SELECT a FROM AuthorEntity a WHERE SIZE(a.prizes) BETWEEN :minPrizes AND :maxPrizes")
	List<AuthorEntity> findByPrizeCountBetween(@Param("minPrizes") int minPrizes, @Param("maxPrizes") int maxPrizes);

	/**
	 * Find authors with at least a certain number of prizes
	 * @param minPrizes Minimum number of prizes
	 * @return List of authors with at least minPrizes prizes
	 */
	@Query("SELECT a FROM AuthorEntity a WHERE SIZE(a.prizes) >= :minPrizes")
	List<AuthorEntity> findByPrizeCountGreaterThanOrEqual(@Param("minPrizes") int minPrizes);
}
