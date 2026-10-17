package com.spire.presentation.packages;

import com.spire.presentation.CustomerData;
import com.spire.presentation.collections.TagCollection;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

public class sprxmca {
   private static final String spr_u201C_ = "custDataLst";
   public spryfz[] spr_u2018_;
   private static final String spr_u2020_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXml";
   public TagCollection spr_u2026_;
   public List<CustomerData> spr_u203C_;
   private static final String spr_u201D_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/tags";
   private static spryfz[] spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "custDataLst", "http://schemas.openxmlformats.org/presentationml/2006/main");
   }

   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2018_.length != 0 || this.spr_u2026_.spr_u203C_.size() != 0) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("custDataLst", "http://schemas.openxmlformats.org/presentationml/2006/main");
         this.spr_u2120__u2539_/* $VF was: spr℠┹ */(sprhfrx);
      }
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null) {
         this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfrx);
      }
   }

   static {
      spryfz[] aspryfz = new spryfz[0];
      boolean flag = true;
      spr_u2031_ = aspryfz;
   }

   public void spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr sprhfr) {
      sprhfr[] asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("custData", "http://schemas.openxmlformats.org/presentationml/2006/main");
      spryfz[] aspryfz = new spryfz[asprhfr.length];
      boolean flag = true;
      this.spr_u2018_ = aspryfz;
      sprkyq sprkyq = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      sprpcz a = sprkyq.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
      sprqkz sprqkz = sprkyq.spr_u2046_;
      String s = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";

      int ax;
      for (int k = ax = 0; k < this.spr_u2018_.length; k = ++ax) {
         this.spr_u2018_[ax] = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(a.spr_u251A_/* $VF was: spr┚ */(asprhfr[ax].spr_u258B__u253B_/* $VF was: spr▋┻ */("id", s)).spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
         String s1 = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2018_[ax].spr_u2018_);
         byte[] axx = null;
         if (this.spr_u2018_[ax].spr_u2026_ != null) {
            axx = this.spr_u2018_[ax].spr_u2026_;
         } else if (this.spr_u2018_[ax].spr_u2031_ != null) {
            sprpdja sprpdja = new sprpdja();

            label40: {
               try {
                  this.spr_u2018_[ax].spr_u2031_.spr_u2022__u2505_/* $VF was: spr•┅ */(sprpdja);
               } catch (Exception exception) {
                  sprpdja = sprpdja;
                  exception.printStackTrace();
                  break label40;
               }

               sprpdja = sprpdja;
            }

            sprpdja.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
            long axxx = sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */();
            if (axxx > 2147483647L) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprrgda.spr_u2156__u201C_/* $VF was: spr⅖“ */("X1y j(+)n+l1ce"))
                     .append(axxx)
                     .append(sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("J)\u0012/\u000f)\u000e?J!\u000b4\u0003!\u001f!J%\u00048J?\u00036\u000fl"))
                     .append(Integer.MAX_VALUE)
                     .toString()
               );
            }

            byte[] abyte1 = new byte[(int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */()];
            flag = true;
            axx = abyte1;
            sprpdja.spr_u2586__u00AC_/* $VF was: spr▆¬ */(axx, 0, axx.length);
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            sprpdja.dispose();
            if (axx != null) {
               String s2 = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(axx);
               this.spr_u203C_.add(new CustomerData(s1, s2));
            }
         }
      }

      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("tags", "http://schemas.openxmlformats.org/presentationml/2006/main")) != null
         && a.spr_u251A_/* $VF was: spr┚ */(sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("id", s)) != null
         && a.spr_u251A_/* $VF was: spr┚ */(sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("id", s)).spr_u2504__u21C7_/* $VF was: spr┄⇇ */().contains("tags")) {
         this.spr_u2026_ = (TagCollection)sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(
               a.spr_u251A_/* $VF was: spr┚ */(sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("id", s)).spr_u2504__u21C7_/* $VF was: spr┄⇇ */()
            )
            .spr_u201D_;
      }
   }

   public sprxmca(sprhfr sprhfr) {
      this.spr_u2018_ = spr_u2031_;
      this.spr_u2026_ = new TagCollection();
      this.spr_u203C_ = new ArrayList<>();
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public sprxmca() {
      this.spr_u2018_ = spr_u2031_;
      this.spr_u2026_ = new TagCollection();
      this.spr_u203C_ = new ArrayList<>();
   }

   public void spr_u2120__u2539_/* $VF was: spr℠┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprkyq sprkyq = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      sprpcz a = sprkyq.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
      sprqkz sprqkz = sprkyq.spr_u2046_;
      String s = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      String s1 = "http://schemas.openxmlformats.org/presentationml/2006/main";

      int ax;
      for (int j = ax = 0; j < this.spr_u2018_.length; j = ax) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("custData", s1);
         String s2 = this.spr_u2018_[ax].spr_u2018_;
         ax++;
         sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */(
            "id",
            s,
            a.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXml", s2).spr_u2539__u2018_/* $VF was: spr┹‘ */()
         );
      }

      this.spr_u2026_.spr_u215A__u2109_/* $VF was: spr⅚℉ */(sprqkz, false);
      if (this.spr_u2026_.getCount() > 0) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("tags", s1)
            .spr_u252E__u253B_/* $VF was: spr┮┻ */(
               "id",
               s,
               a.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/tags", this.spr_u2026_.spr_u201D_.spr_u2018_)
                  .spr_u2539__u2018_/* $VF was: spr┹‘ */()
            );
      }
   }

   public TagCollection spr_u2515__u2550_/* $VF was: spr┕═ */() {
      return this.spr_u2026_;
   }
}
