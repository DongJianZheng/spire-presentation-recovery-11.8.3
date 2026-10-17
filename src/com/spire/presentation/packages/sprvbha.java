package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.sprema;
import com.spire.presentation.packages.sprera;
import com.spire.presentation.packages.sprfxia;
import com.spire.presentation.packages.sprgra;
import com.spire.presentation.packages.sprima;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkma;
import com.spire.presentation.packages.sprqwga;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprtna;
import com.spire.presentation.packages.sprvfia;
import com.spire.presentation.packages.sprwiha;
import com.spire.presentation.packages.sprwvn;
@sprkma(typeName = "serializer")
public class sprvbha {
   @sprema(spr_u2585__u2018_ = "readerHooks")
   public sprwiha[] spr_u2046_;
   @sprera(spr_u2500__u2019_ = "assembly")
   public String spr_u2122_;
   @sprgra(spr_u2585__u2018_ = "outFileName")
   public String spr_u2021_;
   @sprgra(spr_u2585__u2018_ = "nowriter")
   public boolean spr_u2022_;
   @sprgra(spr_u2585__u2018_ = "generateAsInternal")
   public boolean spr_u00AE_;
   @sprema(spr_u2585__u2018_ = "writerHooks")
   public sprwiha[] spr_u00A9_;
   @sprgra(spr_u2585__u2018_ = "implementation")
   public String spr_u2019_;
   @sprgra(spr_u2585__u2018_ = "noreader")
   public boolean spr_u00B6_;
   @sprgra(spr_u2585__u2018_ = "baseSerializer")
   public String spr_u201C_;
   @sprera(spr_u2500__u2019_ = "class")
   public String spr_u2018_;
   @sprema(spr_u2585__u2018_ = "namespaceImports")
   @sprima(spr_u2585__u2018_ = "namespaceImport")
   public String[] spr_u2020_;
   @sprgra(spr_u2585__u2018_ = "namespace")
   public String spr_u2026_;
   @sprgra(spr_u2585__u2018_ = "writer")
   public String spr_u203C_;
   @sprtna(spr_u25A1__u201C_ = 1, spr_u258F__u2018_ = sprqwga.class)
   public int spr_u201D_ = 1;
   @sprgra(spr_u2585__u2018_ = "reader")
   public String spr_u2031_;

   public sprwvn spr_u253B__u21A1__uFEFF__u2014_/* $VF was: spr┻↡﻿— */(int i, int j, int k, sprvfia sprvfia, String s) {
      if ((j & 1) != 0) {
         return this.spr_u252E__u21A0__uFEFF__u2014_/* $VF was: spr┮↠﻿— */(this.spr_u2046_, i, k, sprvfia, s);
      } else if ((j & 2) != 0) {
         return this.spr_u252E__u21A0__uFEFF__u2014_/* $VF was: spr┮↠﻿— */(this.spr_u00A9_, i, k, sprvfia, s);
      } else {
         throw new sprcqq(sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\n9\u0001?\n,\bM\u0001?\u0016\"\u0016"));
      }
   }

   private /* synthetic */ sprwvn spr_u252E__u21A0__uFEFF__u2014_(sprwiha[] arg0, int arg1, int arg2, sprvfia arg3, String arg4) {
        int n;
        sprwvn sprwvn2 = new sprwvn();
        if (arg0 == null) {
            return sprwvn2;
        }
        sprwiha[] sprwihaArray = arg0;
        int n2 = arg0.length;
        int n3 = n = 0;
        while (n3 < n2) {
            block9: {
                sprwiha sprwiha2;
                block10: {
                    boolean bl;
                    block8: {
                        int n4;
                        sprwiha2 = sprwihaArray[n];
                        if (arg2 == 0 && (sprwiha2.spr_u2020_ == null || "".equals(sprwiha2.spr_u2020_)) || arg2 == 1 && (sprwiha2.spr_u201D_ == null || "".equals(sprwiha2.spr_u201D_)) || arg2 == 2 && (sprwiha2.spr_u2026_ == null || "".equals(sprwiha2.spr_u2026_)) || sprwiha2.spr_u2031_ != arg1) break block9;
                        if (sprwiha2.spr_u203C_ == null) break block10;
                        if (sprwiha2.spr_u203C_.spr_u203C_ != null && !"".equals(sprwiha2.spr_u203C_.spr_u203C_) && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)sprwiha2.spr_u203C_.spr_u203C_, (String)arg3.spr_u2551__u250C_()) || sprwiha2.spr_u203C_.spr_u201D_ != null && !"".equals(sprwiha2.spr_u203C_.spr_u201D_) && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)sprwiha2.spr_u203C_.spr_u201D_, (String)arg4)) break block9;
                        if (sprwiha2.spr_u203C_.spr_u2031_ == null || sprwiha2.spr_u203C_.spr_u2031_.length <= 0) break block10;
                        Object[] objectArray = arg3.spr_u2449__u2018_(true);
                        boolean bl2 = false;
                        Object[] objectArray2 = objectArray;
                        int n5 = objectArray.length;
                        int n6 = n4 = 0;
                        while (n6 < n5) {
                            Object object = objectArray2[n4];
                            if (sprjgga.spr_u25D0__u2042__uFEFF__u2014_((Object[])sprwiha2.spr_u203C_.spr_u2031_, (Object)sprriia.spr_u233E__u2022_((Object)object).spr_u2551__u250C_(), (int)0, (int)sprwiha2.spr_u203C_.spr_u2031_.length) != -1) {
                                bl = bl2 = true;
                                break block8;
                            }
                            n6 = ++n4;
                        }
                        bl = bl2;
                    }
                    if (!bl) break block9;
                }
                sprwvn2.spr_u3028__u00AC_((Object)sprwiha2);
            }
            n3 = ++n;
        }
        return sprwvn2;
    }
}
