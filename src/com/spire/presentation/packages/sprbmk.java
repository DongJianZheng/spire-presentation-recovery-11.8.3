package com.spire.presentation.packages;

import java.io.IOException;

public class sprbmk {
   private final int spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final long spr_u203C_;
   private final byte[] spr_u201D_;
   private final long spr_u2031_;

   public long spr_u2503__u2444_/* $VF was: spr┃⑄ */() {
      return this.spr_u203C_;
   }

   public long spr_u25D0__u2440_/* $VF was: spr◐⑀ */() {
      return this.spr_u2031_;
   }

   public long spr_u2526__u2440_/* $VF was: spr┦⑀ */() {
      return this.spr_u2018_;
   }

   public byte[] spr_u2593__u2440_/* $VF was: spr▓⑀ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public int spr_u215B__u2018_/* $VF was: spr⅛‘ */() {
      return this.spr_u2026_;
   }

   public static sprbmk spr_u233E__u224B_/* $VF was: spr⌾≋ */(Object object, int i) throws IOException {
      if (object instanceof sprbmk) {
         return (sprbmk)object;
      }

      sprqik sprqik = com.spire.presentation.packages.sprqik.spr_u2339__u2444_/* $VF was: spr⌹⑄ */(object);
      long j = sprqik.spr_u2339__u2440_/* $VF was: spr⌹⑀ */();
      long k = sprqik.spr_u2339__u2440_/* $VF was: spr⌹⑀ */();
      int l = sprqik.spr_u251F__u2440_/* $VF was: spr┟⑀ */();
      int i1 = sprqik.spr_u2103__u2440_/* $VF was: spr℃⑀ */();
      int j1 = sprqik.spr_u2103__u2440_/* $VF was: spr℃⑀ */();
      byte[] abyte = sprqik.spr_u2449__u2444_/* $VF was: spr⑉⑄ */((int)(i + j), (int)(i + j + k));
      return new sprbmk(j, k, l, i1, j1, abyte);
   }

   public int spr_u2446__u2440_/* $VF was: spr⑆⑀ */() {
      return this.spr_u2020_;
   }

   public String spr_u2580__u2440_/* $VF was: spr▀⑀ */() {
      return sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u201D_);
   }

   private sprbmk(long arg0, long arg1, int arg2, int arg3, int arg4, byte[] arg5) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u2018_ = arg2;
      this.spr_u2026_ = arg3;
      this.spr_u2020_ = arg4;
      this.spr_u201D_ = arg5;
   }
}
