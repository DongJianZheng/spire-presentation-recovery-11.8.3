package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.IDocumentProperty;
import java.util.Date;

public class sprvnca implements IDocumentProperty {
   public String spr_uFE34_;
   public String spr_u2042_;
   public String spr_u2030_;
   public String spr_uFE3C_;
   public sprgtja spr_u2023_;
   public sprgtja spr_u2013_;
   public String spr_uFEFF__u2014_;
   public sprgtja spr_u00AC_;
   public String spr_uFE3B_;
   public String spr_u203B_ = "";
   public String spr_u00A7_;
   public boolean spr_u2046_;
   public int spr_u2122_;
   public String spr_u2021_;
   public String spr_u2022_;
   public String spr_u00AE_;
   public spragp spr_u00A9_;
   public String spr_u2019_;
   public sprgtja spr_u00B6_;
   public String spr_u201C_;
   public sprgtja spr_u2018_;
   public sprfoha spr_u2020_;
   public String spr_u2026_;
   public String spr_u203C_ = "";
   public String spr_u201D_ = "";
   public String spr_u2031_;

   @Override
   public void setCreatedTime(Date date) {
      this.spr_u2540__u2026_/* $VF was: spr╀… */(sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date));
   }

   @Override
   public boolean getSharedDoc() {
      return this.spr_u2046_;
   }

   @Override
   public void spr_u2540__u2026_/* $VF was: spr╀… */(sprgtja sprgtja) {
      this.spr_u2018_ = sprgtja;
   }

   @Override
   public void setContentStatus(String s) {
      this.spr_u201C_ = s;
   }

   @Override
   public int getRevisionNumber() {
      return this.spr_u2122_;
   }

   public sprgtja spr_u2020__u2158_/* $VF was: spr†⅘ */() {
      return this.spr_u00B6_;
   }

   @Override
   public String getSubject() {
      return this.spr_u203C_;
   }

   @Override
   public void setContentType(String s) {
      this.spr_u2019_ = s;
   }

   @Override
   public String getHyperlinkBase() {
      return this.spr_u2042_;
   }

   @Override
   public void spr_u3028__u2026_/* $VF was: spr〨… */(sprgtja sprgtja) {
      this.spr_u2023_ = sprgtja;
   }

   @Override
   public String getCompany() {
      return this.spr_u2021_;
   }

   @Override
   public Date getLastPrinted() {
      return sprgtja.spr_u2503__u2440__uFEFF__u2014_/* $VF was: spr┃⑀﻿— */(this.spr_u215D__u2026_/* $VF was: spr⅝… */());
   }

   @Override
   public void setSharedDoc(boolean i) {
      this.spr_u2046_ = (boolean)i;
   }

   @Override
   public String getLastSavedBy() {
      return this.spr_u00AE_;
   }

   @Override
   public void setTotalEditingTime(long i) {
      sprfoha.spr_u222C__u21C6__uFEFF__u2014_/* $VF was: spr∬⇆﻿— */(i);
   }

   @Override
   public void setManager(String s) {
      this.spr_uFE34_ = s;
   }

   @Override
   public void setCompany(String s) {
      this.spr_u2021_ = s;
   }

   @Override
   public void setApplication(String s) {
      this.spr_uFE3B_ = s;
   }

   @Override
   public String getContentType() {
      return this.spr_u2019_;
   }

   @Override
   public String getCategory() {
      return this.spr_u2030_;
   }

   @Override
   public boolean remove(String s) {
      if (!this.spr_u00A9_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s)) {
         return false;
      }

      this.spr_u00A9_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
      return true;
   }

   @Override
   public void spr_u2031__u2026_/* $VF was: spr‱… */(sprfoha sprfoha) {
      this.spr_u2020_ = sprfoha;
   }

   @Override
   public void setComments(String s) {
      this.spr_u2022_ = s;
   }

   @Override
   public boolean contains(String s) {
      return this.spr_u00A9_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s);
   }

   @Override
   public void setCategory(String s) {
      this.spr_u2030_ = s;
   }

   @Override
   public void set(String s, Object object) throws DocumentEditException {
      if (!(object instanceof Boolean)
         && !(object instanceof Integer)
         && !(object instanceof sprgtja)
         && !(object instanceof String)
         && !(object instanceof Float)
         && !(object instanceof Double)) {
         throw new DocumentEditException(
            sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("DQ^EW\u0010FIBU\u0012_T\u0010FXW\u0010QEAD]]\u0012@@_BU@DK\u0010[C\u0012U@B]B\u001c\u0010")
         );
      }

      this.spr_u00A9_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, object);
   }

   @Override
   public String getAuthor() {
      return this.spr_u201D_;
   }

   @Override
   public void setTemplate(String s) {
      this.spr_u00A7_ = s;
   }

   @Override
   public String getPropertyName(int i) {
      if (i >= 0 && i < this.getCount()) {
         return (String)this.spr_u00A9_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(i);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0, sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013^,\\&^7UcE-H&TcE0\f,Y7\f,Jc^\"B$Im!I|\"^\"A&X&^cB\"A&\u0016cE-H&TN&\u0013M1M.I7I1\f5M/Y&\u0016c")
               )
               .append(i)
               .toString()
         );
      }
   }

   @Override
   public sprgtja spr_u215D__u2026_/* $VF was: spr⅝… */() {
      return this.spr_u2013_;
   }

   @Override
   public void setKeywords(String s) {
      this.spr_u2026_ = s;
   }

   @Override
   public String getFormat() {
      return this.spr_uFEFF__u2014_;
   }

   @Override
   public String getComments() {
      return this.spr_u2022_;
   }

   @Override
   public void setLastPrinted(Date date) {
      this.spr_u258E__u2026_/* $VF was: spr▎… */(sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date));
   }

   @Override
   public sprgtja spr_u222C__u2026_/* $VF was: spr∬… */() {
      return this.spr_u2023_;
   }

   @Override
   public sprfoha spr_u2155__u00B6_/* $VF was: spr⅕¶ */() {
      return this.spr_u2020_;
   }

   @Override
   public void setFormat(String s) {
      this.spr_uFEFF__u2014_ = s;
   }

   public sprvnca() {
      this.spr_u2026_ = "";
      this.spr_u2022_ = "";
      this.spr_u2018_ = sprgtja.spr_u2042_;
      this.spr_u2023_ = sprgtja.spr_u2042_;
      this.spr_u2013_ = sprgtja.spr_u2042_;
      this.spr_u00B6_ = sprgtja.spr_u2042_;
      this.spr_u00AC_ = sprgtja.spr_u2042_;
      this.spr_u2030_ = "";
      this.spr_u201C_ = "";
      this.spr_u2019_ = "";
      this.spr_u00AE_ = "";
      this.spr_uFE3B_ = "";
      this.spr_u2021_ = "";
      this.spr_uFE34_ = "";
      this.spr_uFEFF__u2014_ = "";
      this.spr_u00A7_ = "";
      this.spr_u2020_ = sprfoha.spr_u201D_;
      this.spr_u2042_ = "";
      this.spr_uFE3C_ = "";
      this.spr_u2031_ = "";
      this.spr_u00A9_ = sprigka.spr_u2551__u2444__uFEFF__u2014_/* $VF was: spr║⑄﻿— */();
   }

   public void spr_u2594__u2157_/* $VF was: spr▔⅗ */(sprgtja sprgtja) {
      this.spr_u00B6_ = sprgtja;
   }

   @Override
   public void setHyperlinkBase(String s) {
      this.spr_u2042_ = s;
   }

   @Override
   public Object get(String s) {
      return this.spr_u00A9_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
   }

   @Override
   public Date getLastSavedTime() {
      return sprgtja.spr_u2503__u2440__uFEFF__u2014_/* $VF was: spr┃⑀﻿— */(this.spr_u222C__u2026_/* $VF was: spr∬… */());
   }

   @Override
   public void setLastSavedBy(String s) {
      this.spr_u00AE_ = s;
   }

   @Override
   public long getTotalEditingTime() {
      return sprfoha.spr_u2504__u21C7__uFEFF__u2014_/* $VF was: spr┄⇇﻿— */(this.spr_u2155__u00B6_/* $VF was: spr⅕¶ */());
   }

   @Override
   public String getManager() {
      return this.spr_uFE34_;
   }

   @Override
   public void setSubject(String s) {
      this.spr_u203C_ = s;
   }

   @Override
   public String getTemplate() {
      return this.spr_u00A7_;
   }

   @Override
   public void setRevisionNumber(int i) {
      this.spr_u2122_ = i;
   }

   @Override
   public int getCount() {
      return this.spr_u00A9_.size();
   }

   @Override
   public Date getCreatedTime() {
      return sprgtja.spr_u2503__u2440__uFEFF__u2014_/* $VF was: spr┃⑀﻿— */(this.spr_u322B__u20E1__u2026_/* $VF was: spr㈫⃡… */());
   }

   @Override
   public void setLastSavedTime(Date date) {
      this.spr_u3028__u2026_/* $VF was: spr〨… */(sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date));
   }

   @Override
   public void setAuthor(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public String getKeywords() {
      return this.spr_u2026_;
   }

   public void spr_u2328__u2157_/* $VF was: spr⌨⅗ */(sprgtja sprgtja) {
      this.spr_u00AC_ = sprgtja;
   }

   public String spr_u2541__u2157_/* $VF was: spr╁⅗ */() {
      return this.spr_u2031_;
   }

   @Override
   public String getApplication() {
      return this.spr_uFE3B_;
   }

   @Override
   public String getContentStatus() {
      return this.spr_u201C_;
   }

   public void spr_u233A__u2158_/* $VF was: spr⌺⅘ */(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public void spr_u258E__u2026_/* $VF was: spr▎… */(sprgtja sprgtja) {
      this.spr_u2013_ = sprgtja;
   }

   @Override
   public sprgtja spr_u322B__u20E1__u2026_/* $VF was: spr㈫⃡… */() {
      return this.spr_u2018_;
   }

   public sprgtja spr_u215A__u2157_/* $VF was: spr⅚⅗ */() {
      return this.spr_u00AC_;
   }

   @Override
   public String getTitle() {
      return this.spr_u203B_;
   }

   @Override
   public void setTitle(String s) {
      this.spr_u203B_ = s;
   }
}
