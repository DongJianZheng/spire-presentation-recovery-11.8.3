package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprzjk;
import java.util.Hashtable;

public class sprahk implements sprbj {
   public static final int spr_u2019_ = 8;
   public static final int spr_u00B6_ = 48;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 20;
   public static final int spr_u2020_ = 12;
   public static final int spr_u2026_ = 16;
   public static final int spr_u203C_ = 63;
   private Hashtable spr_u201D_;
   public static final int spr_u2031_ = 0;

   public Hashtable spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return (byte[])this.spr_u201D_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(0));
   }

   public byte[] spr_u257C__u2031_/* $VF was: spr╼‱ */() {
      return (byte[])this.spr_u201D_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(8));
   }

   public byte[] spr_u2589__u201C_/* $VF was: spr▉“ */() {
      return (byte[])this.spr_u201D_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(16));
   }

   private sprahk(Hashtable table) {
      this.spr_u201D_ = table;
   }

   public sprahk(Hashtable table, sprzjk ignored) {
      this(table);
   }

   public sprahk() {
      this(new Hashtable());
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return (byte[])this.spr_u201D_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(20));
   }

   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      return (byte[])this.spr_u201D_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(12));
   }

   public static /* synthetic */ Hashtable spr_u25CD__u2444_(sprahk arg0) {
        return arg0.spr_u201D_;
    }
}
