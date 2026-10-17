package com.spire.presentation.packages;

import java.io.IOException;

public class sprbfn extends sprgbf {
   public static void spr_u2327__u232E_/* $VF was: spr⌧⌮ */(sproen sproen, boolean i, byte[] abyte, int j, int k) throws IOException {
      sproen.spr_u2020__u2502_/* $VF was: spr†│ */((boolean)i, 3, abyte, j, k);
   }

   public static void spr_u2326__u2502_/* $VF was: spr⌦│ */(sproen sproen, boolean i, byte j, byte[] abyte, int k, int l) throws IOException {
      sproen.spr_u2159__u2501_/* $VF was: spr⅙━ */((boolean)i, 3, (byte)j, abyte, k, l);
   }

   public sprbfn(byte[] abyte, boolean i) {
      super(abyte, (boolean)i);
   }

   public sprbfn(sprco sprco) throws IOException {
      super(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"), 0);
   }

   public sprbfn(int i) {
      super(spr_u2587__u201D_/* $VF was: spr▇” */(i), spr_u2476__u201D_/* $VF was: spr⑶” */(i));
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 3, this.spr_u201D_);
   }

   public static int spr_u2326__u232E_/* $VF was: spr⌦⌮ */(boolean i, int j) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, j);
   }

   public sprbfn(byte[] abyte) {
      this(abyte, 0);
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u201D_.length);
   }

   public sprbfn(byte i, int j) {
      super((byte)i, j);
   }

   public sprbfn(byte[] abyte, int i) {
      super(abyte, i);
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }
}
