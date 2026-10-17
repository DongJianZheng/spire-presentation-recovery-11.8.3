package com.spire.presentation.drawing;

import com.spire.presentation.TriState;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.spredz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.spryra;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;

public final class ExtensionList {
   private sprkyq spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private spralq spr_u201D_ = new spralq();
   public static final String spr_u2031_ = "http://www.wps.cn/officeDocument/2018/webExtension";

   public ExtensionList() {
      this.spr_u2026_ = null;
   }

   public void spr_u2026__u253A_/* $VF was: spr…┺ */(String s) {
      this.spr_u201D_.remove(s);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   public boolean isEmpty() {
      return this.spr_u201D_.size() == 0;
   }

   public void spr_u2536__u253A_/* $VF was: spr┶┺ */(sprhfr sprhfr, sprkyq sprkyq) {
      this.spr_u2020_ = sprkyq;
      if (sprhfr != null) {
         Iterator iterator = sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

         label39:
         while (true) {
            Iterator iterator1 = iterator;

            while (iterator1.hasNext()) {
               sprhfr sprhfrx;
               if ((sprhfrx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) == null
                  || !"ext".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  continue label39;
               }

               if (!sprhfrx.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */("uri", "")) {
                  iterator1 = iterator;
               } else {
                  this.spr_u201D_.put(sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("uri", ""), sprhfrx);
                  iterator1 = iterator;
               }
            }

            String a;
            sprhfr sprhfrx;
            if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("webExtensionRef", "http://www.wps.cn/officeDocument/2018/webExtension")) != null
               && (a = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", null)) != null
               && a.length() > 0
               && sprkyq.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2018_.size() > 0) {
               this.spr_u2026_ = sprkyq.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(a).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
            }

            return;
         }
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr, "http://schemas.openxmlformats.org/presentationml/2006/main");
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u201D_.size() > 0) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("extLst", this.spr_u203C_);
         Iterator a;
         Iterator iterator1 = a = this.spr_u201D_.values().iterator();

         while (iterator1.hasNext()) {
            sprhfr ax = (sprhfr)a.next();
            iterator1 = a;
            sprhfrx.spr_u2554__u253B_/* $VF was: spr╔┻ */(ax);
         }
      }

      if (this.spr_u2026_ != null && !"".equals(this.spr_u2026_)) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("extLst", this.spr_u203C_)
            .spr_u25A1__u253B_/* $VF was: spr□┻ */("webExtensionRef", "http://www.wps.cn/officeDocument/2018/webExtension");
         spredz spredz = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2109__u258F_/* $VF was: spr℉▏ */("http://www.wps.cn/officeDocument/2018/webExtension", this.spr_u2026_, TriState.TRUE);
         sprhfrx.spr_u250F__u253B_/* $VF was: spr┏┻ */("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships", spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      }
   }

   public void spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr sprhfr, String s) {
      this.spr_u203C_ = s;
      this.spr_u2536__u253A_/* $VF was: spr┶┺ */(sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", s), sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */());
   }

   public Collection spr_u257D__u2539_/* $VF was: spr╽┹ */() {
      return this.spr_u201D_.values();
   }

   public ExtensionList(sprhfr sprhfr) {
      this.spr_u2026_ = null;
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public sprhfr spr_u253C__u253A_/* $VF was: spr┼┺ */(String s) {
      return (sprhfr)this.spr_u201D_.get(s);
   }

   public sprhfr spr_u2440__u2539_/* $VF was: spr⑀┹ */(String s) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr a;
      if ((a = (sprhfr)this.spr_u201D_.get(s)) == null) {
         (a = (sprhfr)this.spr_u2020_
               .createElement(
                  this.spr_u2020_.spr_u233E__u253B_/* $VF was: spr⌾┻ */("http://schemas.openxmlformats.org/presentationml/2006/main"),
                  "ext",
                  "http://schemas.openxmlformats.org/presentationml/2006/main"
               ))
            .spr_u252E__u253B_/* $VF was: spr┮┻ */("uri", "", s);
         this.spr_u201D_.put(s, a);
      }

      return a;
   }

   public void spr_u253A__u2539_/* $VF was: spr┺┹ */(ExtensionList extensionlist1) {
      Iterator a;
      for (Iterator iterator1 = a = extensionlist1.spr_u201D_.entrySet().iterator(); iterator1.hasNext(); iterator1 = a) {
         spryra spryra = (spryra)a.next();
         this.spr_u201D_.put(spryra.spr_u2447_/* $VF was: spr⑇ */(), ((sprhfr)spryra.spr_u2540_/* $VF was: spr╀ */()).spr_u2242__u253B_/* $VF was: spr≂┻ */(true));
      }
   }
}
