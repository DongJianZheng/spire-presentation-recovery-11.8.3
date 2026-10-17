package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class sprhbb extends sprhgb {
   private List<sprsza> spr_u201D_;
   private sprzya spr_u2031_;

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      outputstream.write(this.spr_u2018_/* $VF was: spr‘ */());
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.hashCode());

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprsza sprsza = (sprsza)iterator.next();
         i += sprsza.hashCode();
      }

      return i;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = ++i) {
         this.spr_u201D_.get(i).spr_u2103__u2046_/* $VF was: spr℃⁆ */(bytearrayoutputstream, i != 0);
      }

      bytearrayoutputstream.write(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      return bytearrayoutputstream.toByteArray();
   }

   public sprhbb(InputStream inputstream, sprcya sprcya) throws IOException {
      super(true);
      int j = 0;
      this.spr_u201D_ = new ArrayList<>();

      for (int i = 0; j <= sprcya.spr_u2021_; j = i) {
         sprsza sprsza = new sprsza(inputstream, sprcya, i != 0);
         i++;
         this.spr_u2538__u2046_/* $VF was: spr┸⁆ */(sprsza);
      }

      this.spr_u2031_ = new sprzya(inputstream, sprcya.spr_u2594__u2046_/* $VF was: spr▔⁆ */());
   }

   public sprhbb(byte[] abyte, sprcya sprcya) throws IOException {
      this(new ByteArrayInputStream(abyte), sprcya);
   }

   public sprsza spr_u2030__u2042_/* $VF was: spr‰⁂ */(int i) {
      return this.spr_u201D_.get(i);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (this.getClass() != object.getClass()) {
         return false;
      }

      sprhbb sprhbb = (sprhbb)object;
      if (this.spr_u201D_ == null && sprhbb.spr_u201D_ != null) {
         return false;
      }

      if (this.spr_u201D_.size() != sprhbb.spr_u201D_.size()) {
         return false;
      }

      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = ++i) {
         sprsza sprszax = this.spr_u201D_.get(i);
         sprsza sprszax__local94_17 = sprhbb.spr_u201D_.get(i);
         if (!sprszax__local94_17.spr_u201D_.equals(sprszax__local94_17.spr_u201D_)) {
            return false;
         }

         if (!sprszax__local94_17.spr_u2031_.equals(sprszax__local94_17.spr_u2031_)) {
            return false;
         }

         if (i != 0 && !sprszax__local94_17.spr_u2026_.equals(sprszax__local94_17.spr_u2026_)) {
            return false;
         }

         if (!sprszax__local94_17.spr_u203C_.equals(sprszax__local94_17.spr_u203C_)) {
            return false;
         }
      }

      return true;
   }

   public sprhbb(List<sprsza> list, sprzya sprzya) {
      super(true);
      this.spr_u201D_ = new ArrayList<>(list);
      this.spr_u2031_ = sprzya;
   }

   public sprzya spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_;
   }

   private void spr_u2538__u2046_(com.spire.presentation.packages.sprsza arg0) {
      java.util.List recoveredValue0 = this.spr_u201D_;
      boolean recoveredValue1 = ((java.util.List)(recoveredValue0)).add((java.lang.Object)(arg0));
      return;
   }
}
