package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class sprdaf extends spryye {
   private List<sprnze> spr_u201D_;
   private sprngf spr_u2031_;

   public sprdaf(byte[] abyte, sproaf sproaf) throws IOException {
      this(new ByteArrayInputStream(abyte), sproaf);
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      outputstream.write(this.spr_u2018_/* $VF was: spr‘ */());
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

   public sprdaf(List<sprnze> list, sprngf sprngf) {
      super(true);
      this.spr_u201D_ = new ArrayList<>(list);
      this.spr_u2031_ = sprngf;
   }

   public sprnze spr_u2030__u2042_/* $VF was: spr‰⁂ */(int i) {
      return this.spr_u201D_.get(i);
   }

   public sprdaf(InputStream inputstream, sproaf sproaf) throws IOException {
      super(true);
      int j = 0;
      this.spr_u201D_ = new ArrayList<>();

      for (int i = 0; j <= sproaf.spr_u201C_; j = i) {
         sprnze sprnze = new sprnze(inputstream, sproaf, i != 0);
         i++;
         this.spr_u2022__u222E_/* $VF was: spr•∮ */(sprnze);
      }

      this.spr_u2031_ = new sprngf(inputstream, sproaf.spr_u2594__u2046_/* $VF was: spr▔⁆ */());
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

      sprdaf sprdafx = (sprdaf)object;
      boolean flag;
      sprdaf sprdafx__local76_14 = sprdafx;
      if (this.spr_u201D_ == null) {
         flag = true;
      } else {
         flag = false;
      }

      if (flag != (sprdafx__local76_14.spr_u201D_ == null)) {
         return false;
      }

      if (this.spr_u201D_ == null) {
         return true;
      }

      if (this.spr_u201D_.size() != sprdafx__local76_14.spr_u201D_.size()) {
         return false;
      }

      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = ++i) {
         sprnze sprnzex = this.spr_u201D_.get(i);
         sprnze sprnzex__local100_17 = sprdafx__local76_14.spr_u201D_.get(i);
         if (!sprnzex__local100_17.spr_u2031_.equals(sprnzex__local100_17.spr_u2031_)) {
            return false;
         }

         if (!sprnzex__local100_17.spr_u201D_.equals(sprnzex__local100_17.spr_u201D_)) {
            return false;
         }

         if (i != 0 && !sprnzex__local100_17.spr_u2026_.equals(sprnzex__local100_17.spr_u2026_)) {
            return false;
         }

         if (!sprnzex__local100_17.spr_u203C_.equals(sprnzex__local100_17.spr_u203C_)) {
            return false;
         }
      }

      return true;
   }

   public sprngf spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i;
      if (this.spr_u201D_ == null) {
         return i;
      }

      i += this.spr_u201D_.hashCode();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprnze sprnze = (sprnze)iterator.next();
         i += sprnze.hashCode();
      }

      return i;
   }

   private void spr_u2022__u222E_(com.spire.presentation.packages.sprnze arg0) {
      java.util.List recoveredValue0 = this.spr_u201D_;
      boolean recoveredValue1 = ((java.util.List)(recoveredValue0)).add((java.lang.Object)(arg0));
      return;
   }
}
