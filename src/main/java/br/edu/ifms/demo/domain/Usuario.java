package br.edu.ifms.demo.domain;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;


@SuppressWarnings("serial")
@Entity
public class Usuario extends AbstractEntity {
	
	@Column(name = "email", unique = true, nullable = false)
	private String email;
	
	@Column(name = "senha", nullable = false)
	private String senha;
	
	@ManyToMany
	@JoinTable(
			name = "usuarios_tem_perfis",
			joinColumns = {@JoinColumn(name="usuario_id", 			
			referencedColumnName = "id")},
			inverseJoinColumns = {@JoinColumn(name = "perfil_id",
			referencedColumnName = "id" )})			
	private List<Perfil> perfis;
	
	@Column(name = "ativo", nullable = false, 
			   columnDefinition = "TINYINT(1)")
	private boolean ativo;
	
	@Column(name = "codigo_verificador", nullable = false, length = 6)
	private String codigoVerificador;
	
	public Usuario() {
		super();
	}
	
	public Usuario(Long id) {
		super.setId(id);
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public List<Perfil> getPerfis() {
		return perfis;
	}

	public void setPerfis(List<Perfil> perfis) {
		this.perfis = perfis;
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}

	public String getCodigoVerificador() {
		return codigoVerificador;
	}

	public void setCodigoVerificador(String codigoVerificador) {
		this.codigoVerificador = codigoVerificador;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(ativo, codigoVerificador, email, perfis, senha);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return ativo == other.ativo && Objects.equals(codigoVerificador, other.codigoVerificador)
				&& Objects.equals(email, other.email) && Objects.equals(perfis, other.perfis)
				&& Objects.equals(senha, other.senha);
	}

	@Override
	public String toString() {
		return "Usuario [email=" + email + ", senha=" + senha + ", perfis=" + perfis + ", ativo=" + ativo
				+ ", codigoVerificador=" + codigoVerificador + "]";
	}
	
	

}
