package com.spire.presentation.packages;

public class sprxay extends sprppx {
   private short spr_u201C_;
   public static final int spr_u2018_ = 1025;
   private short spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private long spr_u201D_;
   private byte[] spr_u2031_;

   public boolean spr_u2447__u2588_/* $VF was: spr⑇█ */() {
      return (this.spr_u203C_ & 2) == 0;
   }

   public boolean spr_u2122__u2588_/* $VF was: spr™█ */() {
      return (this.spr_u203C_ & 128) != 0;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2514__u2587_/* $VF was: spr└▇ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u21C6__u2588_/* $VF was: spr⇆█ */(sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
      this.spr_u2158__u2587_/* $VF was: spr⅘▇ */(sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */());
      this.spr_u2508__u2587_/* $VF was: spr┈▇ */(sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */());
      this.spr_u2594__u2587_/* $VF was: spr▔▇ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(64));
      this.spr_u203C_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
   }

   public boolean spr_u2046__u2551_/* $VF was: spr⁆║ */() {
      return (this.spr_u203C_ & 256) == 0;
   }

   public boolean spr_u21A1__u2587_/* $VF was: spr↡▇ */() {
      return (this.spr_u203C_ & 1) == 0;
   }

   public byte[] spr_u00A7__u2588_/* $VF was: spr§█ */() {
      return this.spr_u2031_;
   }

   public void spr_u00A9__u2588_/* $VF was: spr©█ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 128;
      } else {
         this.spr_u203C_ &= -129;
      }
   }

   public void spr_u2505__u2588_/* $VF was: spr┅█ */(boolean i) {
      if (!i) {
         this.spr_u203C_ |= 64;
      } else {
         this.spr_u203C_ &= -65;
      }
   }

   public int spr_u233E__u2587_/* $VF was: spr⌾▇ */() {
      if ((this.spr_u203C_ & 4) == 4) {
         return 2;
      } else {
         return (this.spr_u203C_ & 8) == 8 ? 1 : 0;
      }
   }

   public void spr_u21C6__u2588_/* $VF was: spr⇆█ */(int i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2514__u2587_/* $VF was: spr└▇ */(long i) {
      this.spr_u201D_ = i;
   }

   public void spr_u2594__u2587_/* $VF was: spr▔▇ */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public void spr_u2508__u2587_/* $VF was: spr┈▇ */(short i) {
      this.spr_u201C_ = (short)i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 80;
   }

   public void spr_uFEFF__u2014__u2588_/* $VF was: spr﻿—█ */(boolean i) {
      if (!i) {
         this.spr_u203C_ |= 1;
      } else {
         this.spr_u203C_ &= -2;
      }
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2242__u2587_/* $VF was: spr≂▇ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2121__u2586_/* $VF was: spr℡▆ */());
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2155__u2587_/* $VF was: spr⅕▇ */());
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2522__u2587_/* $VF was: spr┢▇ */());
      byte[] abyte1 = new byte[64];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u00A7__u2588_/* $VF was: spr§█ */(), 0, abyte, 0, 64);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
   }

   public sprxay() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1025);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)1);
      this.spr_u2514__u2587_/* $VF was: spr└▇ */(16777216L);
      this.spr_u21C6__u2588_/* $VF was: spr⇆█ */(Integer.MAX_VALUE);
      this.spr_u2158__u2587_/* $VF was: spr⅘▇ */((short)0);
      this.spr_u2508__u2587_/* $VF was: spr┈▇ */((short)0);
      this.spr_u203C_ = 1;
      byte[] abyte = new byte[64];
      boolean flag = true;
      this.spr_u2594__u2587_/* $VF was: spr▔▇ */(abyte);
   }

   public int spr_u233B__u2588_/* $VF was: spr⌻█ */() {
      if ((this.spr_u203C_ & 416) == 416) {
         return 0;
      } else {
         return (this.spr_u203C_ & 16) == 16 ? 1 : 2;
      }
   }

   public short spr_u2155__u2587_/* $VF was: spr⅕▇ */() {
      return this.spr_u2020_;
   }

   public void spr_u3180__u2587_/* $VF was: sprㆀ▇ */(int i) {
      if (i == 0) {
         this.spr_u203C_ &= -15;
      } else if (i == 1) {
         this.spr_u203C_ &= -5;
         this.spr_u203C_ |= 8;
      } else {
         this.spr_u203C_ &= -9;
         this.spr_u203C_ |= 4;
      }
   }

   public void spr_u215F__u2551_/* $VF was: spr⅟║ */(boolean i) {
      if (!i) {
         this.spr_u203C_ |= 256;
      } else {
         this.spr_u203C_ &= -257;
      }
   }

   public boolean spr_u250E__u2587_/* $VF was: spr┎▇ */() {
      return (this.spr_u203C_ & 64) == 0;
   }

   public void spr_u2158__u2587_/* $VF was: spr⅘▇ */(short i) {
      this.spr_u2020_ = (short)i;
   }

   public void spr_u2590__u2587_/* $VF was: spr▐▇ */(boolean i) {
      if (!i) {
         this.spr_u203C_ |= 2;
      } else {
         this.spr_u203C_ &= -3;
      }
   }

   public int spr_u2121__u2586_/* $VF was: spr℡▆ */() {
      return this.spr_u2026_;
   }

   public void spr_u2243__u2588_/* $VF was: spr≃█ */(int i) {
      if (i == 2) {
         this.spr_u203C_ &= -433;
      } else if (i == 1) {
         this.spr_u203C_ &= -417;
         this.spr_u203C_ |= 16;
      } else {
         this.spr_u203C_ &= -17;
         this.spr_u203C_ |= 416;
      }
   }

   public long spr_u2242__u2587_/* $VF was: spr≂▇ */() {
      return this.spr_u201D_;
   }

   public short spr_u2522__u2587_/* $VF was: spr┢▇ */() {
      return this.spr_u201C_;
   }
}
