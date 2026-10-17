package com.spire.presentation.packages;

import java.security.Permission;
import java.security.PrivilegedAction;

public final class sprtbl implements PrivilegedAction<Object> {
   public final java.security.Permission spr_u201D_;
   public final java.lang.SecurityManager spr_u2031_;

   @Override
   public Object run() {
      this.spr_u2031_.checkPermission(this.spr_u201D_);
      return null;
   }

   public sprtbl(SecurityManager securitymanager, Permission permission) {
      this.spr_u2031_ = securitymanager;
      this.spr_u201D_ = permission;
   }
}
