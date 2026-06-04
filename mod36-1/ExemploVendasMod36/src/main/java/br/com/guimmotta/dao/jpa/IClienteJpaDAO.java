/**
 * 
 */
package br.com.guimmotta.dao.jpa;

import br.com.guimmotta.dao.generic.jpa.IGenericJapDAO;
import br.com.guimmotta.domain.jpa.Persistente;

/**
 * @author rodrigo.pires
 *
 */
public interface IClienteJpaDAO<T extends Persistente> extends IGenericJapDAO<T, Long>{

}
