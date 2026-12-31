package com.example.relay.orm;

import org.hibernate.Criteria;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

import java.util.List;

public class LegacyHibernateRepository {
    private final SessionFactory sessionFactory;

    public LegacyHibernateRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @SuppressWarnings("unchecked")
    public List<HibernateRelayMessage> findForRecipient(String recipientMsisdn) {
        Session session = sessionFactory.getCurrentSession();
        Criteria criteria = session.createCriteria(HibernateRelayMessage.class);
        criteria.add(Restrictions.eq("recipientMsisdn", recipientMsisdn));
        return criteria.list();
    }

    @SuppressWarnings("unchecked")
    public List<HibernateRelayMessage> findQueuedWithNativeSql() {
        Session session = sessionFactory.getCurrentSession();
        SQLQuery query = session.createSQLQuery(
                "select * from relay_message where status = :status");
        query.addEntity(HibernateRelayMessage.class);
        query.setParameter("status", "QUEUED");
        return query.list();
    }
}
