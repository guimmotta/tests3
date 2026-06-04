/**
 * 
 */
package br.com.guimmotta.dao.jpa;

import br.com.guimmotta.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.guimmotta.domain.jpa.ClienteJpa;

/**
 * @author rodrigo.pires
 *
 */
public class ClienteJpaDAO extends GenericJpaDB1DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

	public ClienteJpaDAO() {
		super(ClienteJpa.class);
	}

}
