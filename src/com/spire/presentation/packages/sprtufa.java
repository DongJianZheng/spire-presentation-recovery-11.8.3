package com.spire.presentation.packages;

import javax.print.DocFlavor;
import javax.print.DocPrintJob;
import javax.print.PrintService;
import javax.print.ServiceUIFactory;
import javax.print.DocFlavor.SERVICE_FORMATTED;
import javax.print.attribute.Attribute;
import javax.print.attribute.AttributeSet;
import javax.print.attribute.PrintServiceAttribute;
import javax.print.attribute.PrintServiceAttributeSet;
import javax.print.event.PrintServiceAttributeListener;

public abstract class sprtufa implements PrintService {
   public sprvrx<DocFlavor> spr_u201D_;
   private sprolfa spr_u2031_ = null;

   @Override
   public boolean isAttributeCategorySupported(Class<? extends Attribute> oclass) {
      Class[] aclass;
      int i = (aclass = this.getSupportedAttributeCategories()).length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(aclass[j], oclass)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public DocFlavor[] getSupportedDocFlavors() {
      sprvrx sprvrx = this.spr_u201D_;
      DocFlavor[] adocflavor = new DocFlavor[this.spr_u201D_.size()];
      boolean flag = true;
      return (javax.print.DocFlavor[])sprvrx.toArray(adocflavor);
   }

   public void spr_u2535__u201D__uFEFF__u2014_/* $VF was: spr┵”﻿— */() {
      synchronized (this) {
         if (this.spr_u2031_ != null) {
            this.spr_u2031_.spr_u2513__u201D__uFEFF__u2014_/* $VF was: spr┓”﻿— */();
         }
      }
   }

   @Override
   public abstract Object getDefaultAttributeValue(Class<? extends Attribute> oclass);

   @Override
   public abstract String getName();

   @Override
   public abstract Class<?>[] getSupportedAttributeCategories();

   @Override
   public void addPrintServiceAttributeListener(PrintServiceAttributeListener printserviceattributelistener) {
      synchronized (this) {
         if (printserviceattributelistener != null) {
            if (this.spr_u2031_ == null) {
               this.spr_u2031_ = new sprolfa(this);
            }

            this.spr_u2031_.spr_u21C6__u201D__uFEFF__u2014_/* $VF was: spr⇆”﻿— */(printserviceattributelistener);
         }
      }
   }

   @Override
   public DocPrintJob createPrintJob() {
      return new sprhufa(this);
   }

   @Override
   public Object getSupportedAttributeValues(Class<? extends Attribute> oclass, DocFlavor docflavor, AttributeSet attributeset) {
      if (docflavor != null) {
         throw new sprrdia();
      } else if (attributeset != null) {
         throw new sprrdia();
      } else {
         return null;
      }
   }

   public sprtufa() {
      this.spr_u201D_ = new sprvrx<>();
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(SERVICE_FORMATTED.PAGEABLE);
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(SERVICE_FORMATTED.PRINTABLE);
   }

   @Override
   public boolean isAttributeValueSupported(Attribute attribute, DocFlavor docflavor, AttributeSet attributeset) {
      return false;
   }

   @Override
   public abstract PrintServiceAttributeSet getAttributes();

   @Override
   public AttributeSet getUnsupportedAttributes(DocFlavor docflavor, AttributeSet attributeset) {
      return null;
   }

   public sprolfa spr_u258B__u201D__uFEFF__u2014_/* $VF was: spr▋”﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, spruns.spr_u2156__u201C_/* $VF was: spr⅖“ */(" :\u0010;\f\"Yo")).append(this.getName()).toString();
   }

   @Override
   public void removePrintServiceAttributeListener(PrintServiceAttributeListener printserviceattributelistener) {
      synchronized (this) {
         if (printserviceattributelistener != null && this.spr_u2031_ != null) {
            this.spr_u2031_.spr_u2584__u201D__uFEFF__u2014_/* $VF was: spr▄”﻿— */(printserviceattributelistener);
            if (this.spr_u2031_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
               this.spr_u2031_.spr_u2501__u201D__uFEFF__u2014_/* $VF was: spr━”﻿— */();
               this.spr_u2031_ = null;
            }
         }
      }
   }

   @Override
   public <T extends PrintServiceAttribute> T getAttribute(Class<T> oclass) {
      Attribute[] aattribute;
      int i = (aattribute = this.getAttributes().toArray()).length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         Attribute attribute;
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */((attribute = aattribute[j]).getClass(), oclass)) {
            return (T)attribute;
         }
      }

      return null;
   }

   @Override
   public boolean isDocFlavorSupported(DocFlavor docflavor) {
      return this.spr_u201D_.contains(docflavor);
   }

   @Override
   public ServiceUIFactory getServiceUIFactory() {
      throw new sprrdia();
   }
}
