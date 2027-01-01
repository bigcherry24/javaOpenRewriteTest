package com.example.relay.orm;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class LegacyHibernateRepository {
    private final SessionFactory sessionFactory;

    public LegacyHibernateRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<HibernateRelayMessage> findForRecipient(String recipientMsisdn) {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery(
                        "from HibernateRelayMessage where recipientMsisdn = :recipientMsisdn",
                        HibernateRelayMessage.class)
                .setParameter("recipientMsisdn", recipientMsisdn)
                .getResultList();
    }

    public List<HibernateRelayMessage> findQueuedWithNativeSql() {
        Session session = sessionFactory.getCurrentSession();
        return session.createNativeQuery(
                        "select * from relay_message where status = :status",
                        HibernateRelayMessage.class)
                .setParameter("status", "QUEUED")
                .getResultList();
    }
}
