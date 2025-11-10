package com.example.re.jsf.bean;

import com.example.re.dao.AgentDAO;
import com.example.re.dao.PropertyDAO;
import com.example.re.model.Agent;
import com.example.re.model.Property;
import com.example.re.model.PropertyCategory;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Named("addListingBean")
@RequestScoped
public class AddListingBean implements Serializable {
	private final PropertyDAO propertyDAO = new PropertyDAO();
	private final AgentDAO agentDAO = new AgentDAO();

	private String title;
	private String description;
	private BigDecimal price;
	private LocalDate listedDate;
	private PropertyCategory category;
	private Long agentId;
	private List<Agent> agents;

	@PostConstruct
	public void init() {
		agents = agentDAO.findAll();
	}

	public String save() {
		Agent agent = agentDAO.findById(agentId).orElse(null);
		if (agent == null) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Select a valid agent", null));
			return null;
		}
		Property p = new Property();
		p.setTitle(title);
		p.setDescription(description);
		p.setPrice(price);
		p.setListedDate(listedDate);
		p.setCategory(category);
		p.setAgent(agent);
		propertyDAO.save(p);
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Listing added"));
		return "toListings";
	}

	public PropertyCategory[] getCategories() {
		return PropertyCategory.values();
	}

	public List<Agent> getAgents() {
		return agents;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public LocalDate getListedDate() {
		return listedDate;
	}

	public void setListedDate(LocalDate listedDate) {
		this.listedDate = listedDate;
	}

	public PropertyCategory getCategory() {
		return category;
	}

	public void setCategory(PropertyCategory category) {
		this.category = category;
	}

	public Long getAgentId() {
		return agentId;
	}

	public void setAgentId(Long agentId) {
		this.agentId = agentId;
	}
}
