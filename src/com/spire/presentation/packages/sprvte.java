package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprche;
import com.spire.presentation.packages.sprcwe;
import com.spire.presentation.packages.sprere;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprtre;
import com.spire.presentation.packages.sprtzd;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprvte {
   private Hashtable spr_u2031_ = new Hashtable();

   public sprvte(sprche sprche) {
      this.spr_u2121__u21C6_/* $VF was: spr℡⇆ */(sprche.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), sprche);
   }

   public sprlre spr_u251F__u21C7_/* $VF was: spr┟⇇ */() {
      sprlre sprlre = new sprlre();
      Enumeration enumeration = this.spr_u2031_.elements();

      while (enumeration.hasMoreElements()) {
         Object object;
         if ((object = enumeration.nextElement()) instanceof Vector) {
            Enumeration enumeration1;
            Enumeration enumeration2 = enumeration1 = ((Vector)object).elements();

            while (enumeration2.hasMoreElements()) {
               enumeration2 = enumeration1;
               sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprche.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration1.nextElement()));
            }
         } else {
            sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprche.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
         }
      }

      return sprlre;
   }

   public sprlre spr_u222F__u222B_/* $VF was: spr∯∫ */(sprtzd sprtzd) {
      sprlre sprlre = new sprlre();
      Object object;
      Enumeration enumeration;
      if ((object = this.spr_u2031_.get(sprtzd)) instanceof Vector) {
         for (Enumeration enumeration1 = enumeration = ((Vector)object).elements(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
            sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */((sprche)enumeration.nextElement());
         }
      } else if (object != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */((sprche)object);
      }

      return sprlre;
   }

   public sprvte spr_u201D__u222B_/* $VF was: spr”∫ */(sprtzd sprtzd, spra spra) {
      sprvte sprvte = new sprvte(this.spr_u2031_);
      sprvte.spr_u2121__u21C6_/* $VF was: spr℡⇆ */(sprtzd, new sprche(sprtzd, new sprcwe(spra)));
      return sprvte;
   }

   public sprvte(sprlre sprlre) {
      super();
      int j = 0;
      this.spr_u2031_ = new Hashtable();

      for (int i = 0; j != sprlre.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         sprche sprche = com.spire.presentation.packages.sprche.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlre.spr_u2534_/* $VF was: spr┴ */(i));
         i++;
         this.spr_u2121__u21C6_/* $VF was: spr℡⇆ */(sprche.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), sprche);
      }
   }

   public sprche spr_u257A__u222B_/* $VF was: spr╺∫ */(sprtzd sprtzd) {
      Object object;
      return (object = this.spr_u2031_.get(sprtzd)) instanceof Vector ? (sprche)((Vector)object).elementAt(0) : (sprche)object;
   }

   public sprtre spr_u2509__u201D_/* $VF was: spr┉” */() {
      return new sprtre(this.spr_u251F__u21C7_/* $VF was: spr┟⇇ */());
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      int i = 0;
      Enumeration enumeration = this.spr_u2031_.elements();

      while (enumeration.hasMoreElements()) {
         Object object;
         if ((object = enumeration.nextElement()) instanceof Vector) {
            i += ((Vector)object).size();
         } else {
            i++;
         }
      }

      return i;
   }

   public sprvte spr_u00AC__u222B_/* $VF was: spr¬∫ */(sprtzd sprtzd) {
      sprvte sprvte = new sprvte(this.spr_u2031_);
      sprvte.spr_u2031_.remove(sprtzd);
      return sprvte;
   }

   public sprvte(sprtre sprtre) {
      this(sprere.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtre.spr_u201C_/* $VF was: spr“ */()));
   }

   public sprvte(Hashtable hashtable) {
      this.spr_u2031_ = this.spr_u3027__u222B_/* $VF was: spr〧∫ */(hashtable);
   }

   public Hashtable spr_u2046__u222B_/* $VF was: spr⁆∫ */() {
      return this.spr_u3027__u222B_/* $VF was: spr〧∫ */(this.spr_u2031_);
   }

   public sprvte(sprere sprere) {
      super();
      int j = 0;
      this.spr_u2031_ = new Hashtable();

      for (int i = 0; j != sprere.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         sprche sprche = com.spire.presentation.packages.sprche.spr_u2531__u201C_/* $VF was: spr┱“ */(sprere.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         this.spr_u2121__u21C6_/* $VF was: spr℡⇆ */(sprche.spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), sprche);
      }
   }

   private void spr_u2121__u21C6_(sprtzd arg0, sprche arg1) {
      Object var3;
      if ((var3 = this.spr_u2031_.get(arg0)) == null) {
         this.spr_u2031_.put(arg0, arg1);
      } else {
         Vector var4;
         sprvte var10000;
         if (var3 instanceof sprche) {
            var4 = new Vector();
            var10000 = this;
            var4.addElement(var3);
            var4.addElement(arg1);
         } else {
            var4 = (Vector)var3;
            var10000 = this;
            var4.addElement(arg1);
         }

         var10000.spr_u2031_.put(arg0, var4);
      }
   }

   private /* synthetic */ Hashtable spr_u3027__u222B_(Hashtable arg0) {
        Enumeration enumeration;
        Hashtable hashtable = new Hashtable();
        Enumeration enumeration2 = enumeration = arg0.keys();
        while (enumeration2.hasMoreElements()) {
            Object k;
            Enumeration enumeration3 = enumeration;
            enumeration2 = enumeration3;
            Object k2 = k = enumeration3.nextElement();
            hashtable.put(k2, arg0.get(k2));
        }
        return hashtable;
    }
}
