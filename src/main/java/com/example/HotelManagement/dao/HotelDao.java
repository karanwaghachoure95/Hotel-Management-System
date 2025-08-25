package com.example.HotelManagement.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.HotelManagement.entity.Hotel;
import com.example.HotelManagement.entity.Otp;

@Repository
public class HotelDao {

	@Autowired
	private SessionFactory factory;


	public boolean doRegister(Hotel user) {
		try (Session session = factory.openSession()) {
			List<Object[]> inf = session.createQuery("select email , username from Hotel", Object[].class)
					.getResultList();
			for (Object row[] : inf) {
				String email = (String) row[0];
				String username = (String) row[1];

				if (email.equals(user.getEmail()) || username.equals(user.getUsername())) {
					return false;
				}
			}

			session.beginTransaction();
			session.save(user);
			session.getTransaction().commit();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean loginPage(Hotel user) {
		try (Session session = factory.openSession()) {
			List<Object[]> inf = session.createQuery("select email, password from Hotel", Object[].class)
					.getResultList();

			for (Object[] row : inf) {
				String email = (String) row[0];
				String password = (String) row[1];
				if (email.equals(user.getEmail()) && password.equals(user.getPassword())) {
					return true;
				}
			}
			return false;
		}
	}

	public boolean doForgotPassword(Hotel user) {
		try (Session session = factory.openSession()) {
			List<String> emails = session.createQuery("select email from Hotel", String.class).getResultList();

			return emails.contains(user.getEmail());
		}
	}

	public void saveOtp(Otp otp) {
		try (Session session = factory.openSession()) {
			session.beginTransaction();
			session.save(otp);
			session.getTransaction().commit();
		}
	}

	
	public boolean checkOtp(String otp, Otp user) {
		try (Session session = factory.openSession()) {
			List<String> otps = session.createQuery("select otp from Otp", String.class).getResultList();
			return otps.contains(otp);
		}
	}

	public boolean setPassword(String email2, String password) {
	    try (Session session = factory.openSession()) {
	        session.beginTransaction();

	        int updated = session.createQuery(
	            "UPDATE Hotel SET password = :pass WHERE email = :email")
	            .setParameter("pass", password)
	            .setParameter("email", email2)
	            .executeUpdate();

	        session.getTransaction().commit();
	        return updated > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}




}
