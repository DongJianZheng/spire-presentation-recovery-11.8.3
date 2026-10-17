package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class sprcle implements sprng {
   private byte[] spr_u2026_;
   private String spr_u203C_;
   private List spr_u201D_;
   private static final List spr_u2031_ = Collections.unmodifiableList(new ArrayList());

   public sprcle(String s, List list, byte[] abyte) {
      this.spr_u203C_ = s;
      this.spr_u201D_ = Collections.unmodifiableList(list);
      this.spr_u2026_ = abyte;
   }

   public sprcle(String s, byte[] abyte) {
      this(s, spr_u2031_, abyte);
   }

   public String spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u203C_;
   }

   public List spr_u2540__u201D_/* $VF was: spr╀” */() {
      return this.spr_u201D_;
   }

   @Override
   public sprcle spr_u2023_/* $VF was: spr‣ */() throws sprboe {
      return this;
   }

   public byte[] spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2026_;
   }
}
