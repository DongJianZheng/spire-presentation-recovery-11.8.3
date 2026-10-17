package com.spire.presentation.packages;

public class sprzas extends sprmur {
   private String spr_u2031_;

   public sprzas(String s) {
      this.spr_u232E__u2544_/* $VF was: spr⌮╄ */(s);
   }

   public String spr_u2247__u2543_/* $VF was: spr≇╃ */() {
      return this.spr_u2031_;
   }

   public sprzas(sprzas sprzas) {
      super(sprzas);
      this.spr_u232E__u2544_/* $VF was: spr⌮╄ */(sprzas.spr_u2031_);
   }

   @Override
   public sprmur spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprzas(this);
   }

   public void spr_u232E__u2544_/* $VF was: spr⌮╄ */(String s) {
      if (null == s) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_ = s;
   }
}
