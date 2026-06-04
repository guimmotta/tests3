/**
 * 
 */
package br.com.guimmotta.dao.jpa;

import br.com.guimmotta.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.guimmotta.domain.jpa.ProdutoJpa;

/**
 * @author rodrigo.pires
 *
 */
public class ProdutoJpaDAO extends GenericJpaDB1DAO<ProdutoJpa, Long> implements IProdutoJpaDAO {

	public ProdutoJpaDAO() {
		super(ProdutoJpa.class);
	}

}
