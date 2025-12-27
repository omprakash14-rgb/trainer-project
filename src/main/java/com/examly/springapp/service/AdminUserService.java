package com.examly.springapp.service;

import com.examly.springapp.model.AdminUser;
import java.util.List;

public interface AdminUserService {
    AdminUser addAdmin(AdminUser adminUser);
    AdminUser getAdmin(Long id);
    AdminUser updateAdmin(Long id, AdminUser adminUser);
    List<AdminUser> getAllAdmins();
}