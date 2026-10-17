package com.spire.presentation.packages;


import com.spire.presentation.packages.spriwa;
import com.spire.presentation.packages.sprmad;
import com.spire.presentation.packages.sprt;
import java.util.Hashtable;

public class sprgrc implements sprt {
   public static final int spr_u2019_ = 63;
   public static final int spr_u00B6_ = 20;
   public static final int spr_u201C_ = 12;
   public static final int spr_u2018_ = 16;
   private Hashtable spr_u2020_;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 48;
   public static final int spr_u2031_ = 0;

   private sprgrc(Hashtable table) {
      this.spr_u2020_ = table;
   }

   public sprgrc(Hashtable table, sprmad ignored) {
      this(table);
   }

   public sprgrc() {
      this(new Hashtable());
   }

   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      return (byte[])this.spr_u2020_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(12));
   }

   public Hashtable spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2020_;
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return (byte[])this.spr_u2020_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(0));
   }

   public byte[] spr_u2589__u201C_/* $VF was: spr▉“ */() {
      return (byte[])this.spr_u2020_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(16));
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return (byte[])this.spr_u2020_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(20));
   }

   public byte[] spr_u257C__u2031_/* $VF was: spr╼‱ */() {
      return (byte[])this.spr_u2020_.get(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(8));
   }

   public static /* synthetic */ Hashtable spr_u2532__uFE3B_(sprgrc arg0) {
        return arg0.spr_u2020_;
    }
}
