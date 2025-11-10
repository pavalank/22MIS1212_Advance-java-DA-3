package com.example.re.jsf.bean;

import com.example.re.dao.PropertyDAO;
import com.example.re.model.Property;
import com.example.re.model.PropertyCategory;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.faces.event.AjaxBehaviorEvent;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Named("listingBean")
@ViewScoped
public class ListingBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private final PropertyDAO propertyDAO = new PropertyDAO();
	private List<Property> properties;
	private PropertyCategory filterCategory;
	private BigDecimal filterMaxPrice;
	private String sortField = "listedDate";
	private boolean ascending = true;
	private int pageSize = 10;
	private int currentPage = 0;

	@PostConstruct
	public void init() {
		loadProperties();
	}

	private void loadProperties() {
		properties = new ArrayList<>(propertyDAO.findAll(filterCategory, filterMaxPrice, sortField, ascending, pageSize, currentPage));
	}

	public void applyFilters(AjaxBehaviorEvent event) {
		currentPage = 0; // Reset to first page when filtering
		loadProperties();
	}

	public void sort(String field) {
		if (field.equals(sortField)) {
			ascending = !ascending; // Toggle direction if same field
		} else {
			sortField = field;
			ascending = true; // Default to ascending for new field
		}
		loadProperties();
	}

	public String sortAction(String field) {
		sort(field);
		return null;
	}

	public void nextPage() {
		if (properties != null && properties.size() >= pageSize) { // If we have a full page, there might be more
			currentPage++;
			loadProperties();
		}
	}

	public void previousPage() {
		if (currentPage > 0) {
			currentPage--;
			loadProperties();
		}
	}

	public boolean isHasNextPage() {
		return properties != null && properties.size() >= pageSize;
	}

	public boolean isHasPreviousPage() {
		return currentPage > 0;
	}

	public String getSortIconClass(String field) {
		if (!field.equals(sortField)) {
			return "sort-none";
		}
		return ascending ? "sort-asc" : "sort-desc";
	}

	public PropertyCategory[] getAllCategories() {
		return PropertyCategory.values();
	}

	public boolean isEmpty() {
		return properties == null || properties.isEmpty();
	}

	public boolean isNoResults() {
		return isEmpty();
	}

	public String getResultSummary() {
		if (isEmpty()) {
			return "No properties found with the current filters.";
		}
		int start = currentPage * pageSize + 1;
		int end = currentPage * pageSize + properties.size();
		return "Showing " + start + " to " + end + " of " + (properties.size() < pageSize ? end : end + "+") + " properties";
	}

	public String clearFilters() {
		filterCategory = null;
		filterMaxPrice = null;
		currentPage = 0;
		loadProperties();
		return null;
	}

	public List<Property> getProperties() {
		return properties;
	}

	public PropertyCategory getFilterCategory() {
		return filterCategory;
	}

	public void setFilterCategory(PropertyCategory filterCategory) {
		this.filterCategory = filterCategory;
	}

	public BigDecimal getFilterMaxPrice() {
		return filterMaxPrice;
	}

	public void setFilterMaxPrice(BigDecimal filterMaxPrice) {
		this.filterMaxPrice = filterMaxPrice;
	}

	public String getSortField() {
		return sortField;
	}

	public void setSortField(String sortField) {
		this.sortField = sortField;
	}

	public boolean isAscending() {
		return ascending;
	}

	public void setAscending(boolean ascending) {
		this.ascending = ascending;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getCurrentPage() {
		return currentPage;
	}

	public void setCurrentPage(int currentPage) {
		this.currentPage = currentPage;
	}
}
