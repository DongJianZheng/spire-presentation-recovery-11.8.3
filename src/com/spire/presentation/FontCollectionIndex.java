package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprycq;

public enum FontCollectionIndex {
   NONE(sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("a8A2"), (byte)0),
   MINOR(sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aF9@%"), (byte)1),
   MAJOR(sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aN=@%"), (byte)2);

   private String spr_u203C_;
   private byte spr_u201D_;

   public static FontCollectionIndex getFontCollectionIndexFromValue(long i) {
      FontCollectionIndex[] afontcollectionindex = values();

      int a;
      for (int k = a = 0; k < afontcollectionindex.length; k = ++a) {
         if (i == afontcollectionindex[a].getValue()) {
            return afontcollectionindex[a];
         }
      }

      throw new sprdmia(sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("a8\u000f?N!Jw[?F$\u000f\u0011@9[\u0014@;C2L#F8A\u001eA3J/"));
   }

   public byte getValue() {
      return this.spr_u201D_;
   }

   static {
      FontCollectionIndex[] afontcollectionindex = new FontCollectionIndex[3];
      boolean flag = true;
      afontcollectionindex[0] = NONE;
      afontcollectionindex[1] = MINOR;
      afontcollectionindex[2] = MAJOR;
   }

   public String getName() {
      return this.spr_u203C_;
   }

   private FontCollectionIndex(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
