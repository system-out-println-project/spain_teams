package org.example;

import java.util.Collections;
import java.util.List;

import org.example.model.SpainTeam;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TeamController {
	@Autowired
	private SessionFactory sessionFactory;
	
	@GetMapping("/liga1")
	public String getLiga1(Model model) {;
		Session session = sessionFactory.openSession();
		session.beginTransaction();

		List<SpainTeam> teams  = session.createQuery("from SpainTeam where liga = 1", SpainTeam.class).getResultList();
        Collections.sort(teams, (o1, o2) -> o1.getName().compareTo(o2.getName()));
        model.addAttribute("teams", teams);
        Collections.sort(teams, (o1, o2) -> o1.getPosition().compareTo(o2.getPosition()));
        List<SpainTeam> top5 = teams.subList(0, 4);
        model.addAttribute("top5", top5);
        session.getTransaction().commit();

        return "liga1";
	}
	
	@GetMapping("/liga2")
	public String getLiga2(Model model) {
		Session session = sessionFactory.openSession();
		session.beginTransaction();

		List<SpainTeam> teams  = session.createQuery("from SpainTeam where liga = 2", SpainTeam.class)
				.setFirstResult(0) 
			    .setMaxResults(10)
			    .getResultList();
        Collections.sort(teams, (o1, o2) -> o1.getName().compareTo(o2.getName()));
        model.addAttribute("teams", teams);
        session.getTransaction().commit();

        return "liga2";
	}
}
