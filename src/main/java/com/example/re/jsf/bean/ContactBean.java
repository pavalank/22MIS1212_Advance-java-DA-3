package com.example.re.jsf.bean;

import com.example.re.dao.CustomerDAO;
import com.example.re.dao.InquiryDAO;
import com.example.re.dao.PropertyDAO;
import com.example.re.model.Customer;
import com.example.re.model.Inquiry;
import com.example.re.model.Property;

import jakarta.faces.application.FacesMessage;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.time.LocalDate;

@Named("contactBean")
@RequestScoped
public class ContactBean implements Serializable {
	private final PropertyDAO propertyDAO = new PropertyDAO();
	private final CustomerDAO customerDAO = new CustomerDAO();
	private final InquiryDAO inquiryDAO = new InquiryDAO();

	private Long propertyId;
	private transient Property selectedProperty;
	private String customerName;
	private String customerEmail;
	private String customerPhone;
	private String message;

	public String submit() {
		Property p = propertyDAO.findById(propertyId).orElse(null);
		if (p == null) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Invalid property", null));
			return null;
		}
		Customer customer = customerDAO.findByEmail(customerEmail).orElseGet(() -> {
			Customer c = new Customer();
			c.setName(customerName);
			c.setEmail(customerEmail);
			c.setPhone(customerPhone);
			customerDAO.saveOrUpdate(c);
			return c;
		});
		Inquiry inq = new Inquiry();
		inq.setProperty(p);
		inq.setCustomer(customer);
		inq.setMessage(message);
		inq.setInquiryDate(LocalDate.now());
		inquiryDAO.save(inq);
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Inquiry sent to seller"));
		return "toListings";
	}

	public Property getSelectedProperty() {
		if (propertyId == null) {
			return null;
		}
		if (selectedProperty == null || selectedProperty.getId() == null || !propertyId.equals(selectedProperty.getId())) {
			selectedProperty = propertyDAO.findById(propertyId).orElse(null);
		}
		return selectedProperty;
	}

	public Long getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(Long propertyId) {
		this.propertyId = propertyId;
		this.selectedProperty = null;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
}
