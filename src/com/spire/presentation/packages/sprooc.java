package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprooc implements sprwb {
   private Hashtable spr_u201D_;
   private Vector spr_u2031_;

   public Vector spr_u21C6__u2022_/* $VF was: spr⇆• */() {
      return this.spr_u2031_;
   }

   public void spr_u2579__u2030_/* $VF was: spr╹‰ */(ObjectOutputStream objectoutputstream) throws IOException {
      if (this.spr_u2031_.size() == 0) {
         objectoutputstream.writeObject(new Hashtable());
         objectoutputstream.writeObject(new Vector());
      } else {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         sprope sprope = new sprope(bytearrayoutputstream);

         Enumeration enumeration;
         for (Enumeration enumeration1 = enumeration = this.spr_u2109_/* $VF was: spr℉ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
            sprtzd sprtzd = (sprtzd)enumeration.nextElement();
            sprope.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(sprtzd);
            sprope.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */((spra)this.spr_u201D_.get(sprtzd));
         }

         objectoutputstream.writeObject(bytearrayoutputstream.toByteArray());
      }
   }

   public void spr_u2031__u2030_/* $VF was: spr‱‰ */(ObjectInputStream objectinputstream) throws IOException, ClassNotFoundException {
      Object object;
      if ((object = objectinputstream.readObject()) instanceof Hashtable) {
         this.spr_u201D_ = (Hashtable)object;
         this.spr_u2031_ = (Vector)objectinputstream.readObject();
      } else {
         sprgle sprglex;
         sprgle sprglex__local45_17 = sprglex = new sprgle((byte[])object);

         sprtzd sprtzd;
         while ((sprtzd = (sprtzd)sprglex__local45_17.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
            sprglex__local45_17 = sprglex__local45_17;
            this.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, sprglex__local45_17.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
         }
      }
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2031_.elements();
   }

   @Override
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      if (this.spr_u201D_.containsKey(sprtzd)) {
         this.spr_u201D_.put(sprtzd, spra);
      } else {
         this.spr_u201D_.put(sprtzd, spra);
         this.spr_u2031_.addElement(sprtzd);
      }
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public sprooc() {
      this(new Hashtable(), new Vector());
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return (spra)this.spr_u201D_.get(sprtzd);
   }

   public Hashtable spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u201D_;
   }

   public sprooc(Hashtable hashtable, Vector vector) {
      this.spr_u201D_ = hashtable;
      this.spr_u2031_ = vector;
   }
}
