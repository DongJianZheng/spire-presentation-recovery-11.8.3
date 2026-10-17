package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprysa {
   private sprz spr_u2018_;
   private String spr_u2020_;
   private String spr_u2026_;
   private List spr_u203C_;
   private List spr_u201D_ = new ArrayList();
   public static final String spr_u2031_ = "1.3.6.1.4.1.8005.100.100.4";

   public String spr_u2538__u201D_/* $VF was: spr┸” */() {
      return this.spr_u2026_;
   }

   public List spr_u2553__u201D_/* $VF was: spr╓” */() {
      return this.spr_u201D_;
   }

   public sprz spr_u2444__u201D_/* $VF was: spr⑄” */() {
      return this.spr_u2018_;
   }

   public List spr_u232C__u2021_/* $VF was: spr⌬‡ */() {
      return this.spr_u203C_;
   }

   public String spr_u203C__u2021_/* $VF was: spr‼‡ */() {
      return this.spr_u2020_;
   }

   public sprysa(sprz sprz) {
      this.spr_u203C_ = new ArrayList();
      if (sprz == null) {
         throw new IllegalArgumentException(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("b|y`uG@A]QAGQ\t\u0014r@GFZVF@VwVFG]U]PUGQ\u0013]@\u0014}a\u007fx"));
      }

      this.spr_u2018_ = sprz;
      sprawa[] asprawa;
      if ((asprawa = sprz.spr_u00B6_/* $VF was: spr¶ */("1.3.6.1.4.1.8005.100.100.4")) != null) {
         try {
            for (int i = 0; i != asprawa.length; i++) {
               spriie spriie;
               String s;
               int j;
               if ((
                        j = (s = ((sprcae)(spriie = com.spire.presentation.packages.spriie.spr_u2531__u201C_/* $VF was: spr┱“ */(asprawa[i].spr_u2551__u00AC_/* $VF was: spr║¬ */()[0]))
                                    .spr_u2153__u21AE_/* $VF was: spr⅓↮ */()
                                    .spr_u2542__u2019_/* $VF was: spr╂’ */()[0]
                                 .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
                              .spr_u2327_/* $VF was: spr⌧ */())
                           .indexOf("://")
                     )
                     < 0
                  || j == s.length() - 1) {
                  throw new IllegalArgumentException(
                     new StringBuilder()
                        .insert(0, sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("O;izh4n5i3c=-5kz[\u0015@\t-*b6d9t\u001bx.e5\u007f3y#-`-\u0001"))
                        .append(s)
                        .append("]")
                        .toString()
                  );
               }

               this.spr_u2020_ = s.substring(0, j);
               this.spr_u2026_ = s.substring(j + 3);
               if (spriie.spr_u2594__u21AE_/* $VF was: spr▔↮ */() != 1) {
                  throw new IllegalArgumentException(
                     new StringBuilder()
                        .insert(
                           0,
                           sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "e{~g\u0013UG@A]QAGQ\u0013BRXFQ@\u0014RFV\u0014][G\u0014VZP[WQW\u0014RG\u0013[P@V@\u0013GGFZZTG\u001f\u0014C[_]PMrAG\\\\FZ@J\u0014\u000e\u0014"
                           )
                        )
                        .append(s)
                        .toString()
                  );
               }

               sprxue[] asprxue = (sprxue[])spriie.spr_u2551__u00AC_/* $VF was: spr║¬ */();

               int k;
               for (int l = k = 0; l != asprxue.length; l = ++k) {
                  String s1 = new String(asprxue[k].spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
                  sprmsa sprmsa = new sprmsa(this, s1);
                  if (!this.spr_u201D_.contains(s1) && s1.startsWith(new StringBuilder().insert(0, "/").append(this.spr_u2020_).append("/").toString())) {
                     this.spr_u201D_.add(s1);
                     this.spr_u203C_.add(sprmsa);
                  }
               }
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw illegalargumentexception;
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018l>a#-?c9b>h>-\fB\u0017^zh\"y?c)d5czd4-\u001bNzd)~/h>-8tz"))
                  .append(sprz.spr_u2022_/* $VF was: spr• */())
                  .toString()
            );
         }
      }
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("b|\u0014\u0013\u0014\u0013\u0014\u0013\u000e"))
         .append(this.spr_u2020_)
         .append("\n")
         .append(sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012b)y\nb(y`"))
         .append(this.spr_u2026_)
         .append("\n")
         .append(sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("rbu}G\u0013\u0014\u0013\u000e"))
         .append(this.spr_u203C_)
         .toString();
   }
}
