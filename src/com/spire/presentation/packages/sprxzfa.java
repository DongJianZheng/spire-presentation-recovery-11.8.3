package com.spire.presentation.packages;

import com.spire.presentation.ShapeAlignmentEnum;
import java.nio.charset.Charset;
import java.nio.charset.spi.CharsetProvider;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class sprxzfa extends CharsetProvider {
   private static final String spr_u00A9_ = "X-MODIFIED-UTF-7";
   private List spr_u2019_;
   private Charset spr_u00B6_;
   private static final String[] spr_u201C_;
   private static final String[] spr_u2018_;
   private static final String[] spr_u2020_;
   private static final String spr_u2026_ = "X-UTF-7-OPTIONAL";
   private Charset spr_u203C_;
   private Charset spr_u201D_;
   private static final String spr_u2031_ = "UTF-7";

   public sprxzfa() {
      this.spr_u203C_ = new sprsbga("UTF-7", spr_u2020_, false);
      this.spr_u201D_ = new sprsbga("X-UTF-7-OPTIONAL", spr_u201C_, true);
      this.spr_u00B6_ = new spruega("X-MODIFIED-UTF-7", spr_u2018_);
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = this.spr_u203C_;
      aobject[1] = this.spr_u00B6_;
      aobject[2] = this.spr_u201D_;
      this.spr_u2019_ = Arrays.asList(aobject);
   }

   @Override
   public Charset charsetForName(String s) {
      s = s.toUpperCase(Locale.US);
      Iterator iterator = this.spr_u2019_.iterator();

      while (iterator.hasNext()) {
         Charset charset;
         if ((charset = (Charset)iterator.next()).name().equals(s)) {
            return charset;
         }
      }

      iterator = this.spr_u2019_.iterator();

      while (iterator.hasNext()) {
         Charset charset1;
         if ((charset1 = (Charset)iterator.next()).aliases().contains(s)) {
            return charset1;
         }
      }

      return null;
   }

   @Override
   public Iterator charsets() {
      return this.spr_u2019_.iterator();
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0019]\u0014[\u0013Qz%z%zA\u0003Rz#");
      astring[1] = ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("He^xBuDrN\u0007:c_p<");
      astring[2] = sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("LzF\u0011We%b&");
      astring[3] = ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("n&dMu&\u0004:\u00039");
      spr_u2020_ = astring;
      astring = new String[2];
      flag = true;
      astring[0] = sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f9\u0005R\u0014&f!e9\u0018D\u0003]\u0018Z\u0016X");
      astring[1] = ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001bYpH\u001b9\u0007>\u0004&y[bByEwG");
      spr_u201C_ = astring;
      astring = new String[5];
      flag = true;
      astring[0] = sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lz]\u001aU\u00079\u001a[\u0013]\u0011]\u0012PzA\u0003Rz#");
      astring[1] = ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001bB{Jf?\u001bFyO\u007fM\u007fNr&c_p<");
      astring[2] = sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f9\u001eY\u0016Dc9\u001a[\u0013]\u0011]\u0012PzA\u0003Rz#");
      astring[3] = ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001bYpH\u0005>\u0006:");
      astring[4] = sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f9\u0005R\u00149d!g%");
      spr_u2018_ = astring;
   }
}
