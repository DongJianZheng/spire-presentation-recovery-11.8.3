package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

public abstract class spreiia extends sprzlia {
   public static String spr_u201D_ = ".cctor";
   public static String spr_u2031_ = ".ctor";

   @Override
   public int spr_u252E__u2019_/* $VF was: spr┮’ */() {
      return 1;
   }

   public Object spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(Object[] aobject) {
      return this.spr_u258A__u2242__uFEFF__u2014_/* $VF was: spr▊≂﻿— */(0, null, aobject, null);
   }

   @Override
   public sprvfia spr_u2440__u222E__uFEFF__u2014_/* $VF was: spr⑀∮﻿— */() {
      throw new sprrdia();
   }

   public abstract Constructor spr_u232E__u2242__uFEFF__u2014_/* $VF was: spr⌮≂﻿— */();

   public abstract Object spr_u258A__u2242__uFEFF__u2014_/* $VF was: spr▊≂﻿— */(int i, sprqjia sprqjia, Object[] aobject, sprvfja sprvfja);

   public static spreiia spr_u2547__u2242__uFEFF__u2014_/* $VF was: spr╇≂﻿— */(Constructor constructor) {
      int i;
      boolean flag = Modifier.isPublic(i = constructor.getModifiers());
      boolean flag1 = Modifier.isStatic(i);
      boolean flag2 = false;
      int j = sprclia.spr_u2516__u2242__uFEFF__u2014_/* $VF was: spr┖≂﻿— */(flag, flag2, flag1);
      return new sprxfia(constructor, j);
   }
}
