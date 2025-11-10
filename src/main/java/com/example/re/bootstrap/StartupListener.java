package com.example.re.bootstrap;

import com.example.re.dao.AgentDAO;
import com.example.re.dao.PropertyDAO;
import com.example.re.model.Agent;
import com.example.re.model.Property;
import com.example.re.model.PropertyCategory;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.math.BigDecimal;
import java.time.LocalDate;

@WebListener
public class StartupListener implements ServletContextListener {
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		AgentDAO agentDAO = new AgentDAO();
		PropertyDAO propertyDAO = new PropertyDAO();
		if (agentDAO.findAll().isEmpty()) {
			Agent a1 = new Agent();
			a1.setName("Alice Agent");
			a1.setEmail("alice@agency.com");
			a1.setPhone("+1-555-1001");
			agentDAO.saveOrUpdate(a1);

			Agent a2 = new Agent();
			a2.setName("Bob Broker");
			a2.setEmail("bob@agency.com");
			a2.setPhone("+1-555-1002");
			agentDAO.saveOrUpdate(a2);

			Property p1 = new Property();
			p1.setTitle("Modern Apartment Downtown");
			p1.setDescription("2BHK, close to metro.");
			p1.setPrice(new BigDecimal("85000"));
			p1.setListedDate(LocalDate.now().minusDays(3));
			p1.setCategory(PropertyCategory.APARTMENT);
			p1.setAgent(a1);
			propertyDAO.save(p1);

			Property p2 = new Property();
			p2.setTitle("Spacious Suburban House");
			p2.setDescription("4 bed, garden, garage.");
			p2.setPrice(new BigDecimal("210000"));
			p2.setListedDate(LocalDate.now().minusDays(7));
			p2.setCategory(PropertyCategory.HOUSE);
			p2.setAgent(a2);
			propertyDAO.save(p2);
		}
	}
}
