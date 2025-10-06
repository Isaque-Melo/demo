package br.edu.ifms.demo.domain;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

@SuppressWarnings("serial")
@Entity
@Table(name = "agendamentos")
public class Agendamento extends AbstractEntity {
	
	@ManyToOne
	@JoinColumn(name = "id_especialidade")
	private Especialidade especilidade;
	
	@ManyToOne
	@JoinColumn(name = "id_medico")
	private Medico medico;
	
	@ManyToOne
	@JoinColumn(name = "id_paciente")
	private Paciente paciente;
	
	@ManyToOne
	@JoinColumn(name = "id_horario")
	private Horario horario;
	
	
	@Column(name = "data_consulta")
	@DateTimeFormat(iso=ISO.DATE)
	private LocalDate dataConsulta;


	public Especialidade getEspecilidade() {
		return especilidade;
	}


	public void setEspecilidade(Especialidade especilidade) {
		this.especilidade = especilidade;
	}


	public Medico getMedico() {
		return medico;
	}


	public void setMedico(Medico medico) {
		this.medico = medico;
	}


	public Paciente getPaciente() {
		return paciente;
	}


	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}


	public Horario getHorario() {
		return horario;
	}


	public void setHorario(Horario horario) {
		this.horario = horario;
	}


	public LocalDate getDataConsulta() {
		return dataConsulta;
	}


	public void setDataConsulta(LocalDate dataConsulta) {
		this.dataConsulta = dataConsulta;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(dataConsulta, especilidade, horario, medico, paciente);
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
		Agendamento other = (Agendamento) obj;
		return Objects.equals(dataConsulta, other.dataConsulta) && Objects.equals(especilidade, other.especilidade)
				&& Objects.equals(horario, other.horario) && Objects.equals(medico, other.medico)
				&& Objects.equals(paciente, other.paciente);
	}


	@Override
	public String toString() {
		return "Agendamento [especilidade=" + especilidade + ", medico=" + medico + ", paciente=" + paciente
				+ ", horario=" + horario + ", dataConsulta=" + dataConsulta + "]";
	}
	
	
	

}
