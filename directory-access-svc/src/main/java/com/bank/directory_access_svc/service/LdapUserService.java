package com.bank.directory_access_svc.service;

import com.bank.directory_access_svc.model.PartnerUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ldap.core.DirContextAdapter;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.support.LdapNameBuilder;
import org.springframework.stereotype.Service;
import javax.naming.Name;

@Service
public class LdapUserService {

    @Autowired
    private LdapTemplate ldapTemplate;

    public void createUser(PartnerUser user) {
        Name dn = LdapNameBuilder.newInstance()
                .add("ou", "partners")
                .add("ou", user.getOrganization())
                .add("uid", user.getUid())
                .build();

        DirContextAdapter context = new DirContextAdapter(dn);
        context.setAttributeValues("objectClass",
                new String[]{"inetOrgPerson", "top"});
        context.setAttributeValue("cn", user.getCn());
        context.setAttributeValue("sn", user.getSn());
        context.setAttributeValue("uid", user.getUid());
        context.setAttributeValue("mail", user.getMail());
        context.setAttributeValue("userPassword", user.getPassword());

        ldapTemplate.bind(context);
    }

    public PartnerUser getUser(String uid, String organization) {
        Name dn = LdapNameBuilder.newInstance()
                .add("ou", "partners")
                .add("ou", organization)
                .add("uid", uid)
                .build();

        DirContextAdapter context =
                (DirContextAdapter) ldapTemplate.lookup(dn);

        PartnerUser user = new PartnerUser();
        user.setUid(context.getStringAttribute("uid"));
        user.setCn(context.getStringAttribute("cn"));
        user.setSn(context.getStringAttribute("sn"));
        user.setMail(context.getStringAttribute("mail"));
        return user;
    }

    public void deleteUser(String uid, String organization) {
        Name dn = LdapNameBuilder.newInstance()
                .add("ou", "partners")
                .add("ou", organization)
                .add("uid", uid)
                .build();
        ldapTemplate.unbind(dn);
    }

    public boolean authenticate(String uid, String organization, String password) {
        try {
            Name dn = LdapNameBuilder.newInstance()
                    .add("ou", "partners")
                    .add("ou", organization)
                    .add("uid", uid)
                    .build();
            DirContextAdapter ctx = (DirContextAdapter) ldapTemplate.lookup(dn);
            Object storedPasswordObj = ctx.getAttributes().get("userPassword").get();

            String storedPassword;
            if (storedPasswordObj instanceof byte[]) {
                storedPassword = new String((byte[]) storedPasswordObj);
            } else {
                storedPassword = storedPasswordObj.toString();
            }

            return storedPassword.equals(password);
        } catch (Exception e) {
            return false;
        }
    }
}