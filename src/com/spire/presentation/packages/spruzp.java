package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

public final class spruzp extends sprrbq {
   private final spracq<String, sprrbq> spr_u2031_ = new spracq<>();

   @Override
   public boolean equals(Object object) {
      return object == this || object instanceof spruzp && ((spruzp)object).spr_u2031_.equals(this.spr_u2031_);
   }

   public void spr_u251F__u2530_/* $VF was: spr┟┰ */(String s, Character character) {
      this.spr_u215D__u2531_/* $VF was: spr⅝┱ */(s, character == null ? sprqiq.spr_u2031_ : new sprpcq(character));
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public spruzp spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      spruzp spruzp = new spruzp();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spruzp.spr_u215D__u2531_/* $VF was: spr⅝┱ */((String)entry.getKey(), ((sprrbq)entry.getValue()).spr_u2547__u2509_/* $VF was: spr╇┉ */());
      }

      return spruzp;
   }

   public sprrbq spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      return this.spr_u2031_.remove(s);
   }

   public sprrbq spr_u251A_/* $VF was: spr┚ */(String s) {
      return this.spr_u2031_.get(s);
   }

   public void spr_u2538__u2530_/* $VF was: spr┸┰ */(String s, Number number) {
      this.spr_u215D__u2531_/* $VF was: spr⅝┱ */(s, number == null ? sprqiq.spr_u2031_ : new sprpcq(number));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public Set<String> spr_u2447__u2531_/* $VF was: spr⑇┱ */() {
      return this.spr_u2031_.keySet();
   }

   public sprpcq spr_u2153__u2531_/* $VF was: spr⅓┱ */(String s) {
      return (sprpcq)this.spr_u2031_.get(s);
   }

   public void spr_u215D__u2531_/* $VF was: spr⅝┱ */(String s, sprrbq sprrbq) {
      this.spr_u2031_.put(s, sprrbq == null ? sprqiq.spr_u2031_ : sprrbq);
   }

   public void spr_u2512__u2531_/* $VF was: spr┒┱ */(String s, String s1) {
      this.spr_u215D__u2531_/* $VF was: spr⅝┱ */(s, s1 == null ? sprqiq.spr_u2031_ : new sprpcq(s1));
   }

   public spruzp spr_u2550__u2530_/* $VF was: spr═┰ */(String s) {
      return (spruzp)this.spr_u2031_.get(s);
   }

   public Set<Entry<String, sprrbq>> spr_u254B__u2530_/* $VF was: spr╋┰ */() {
      return this.spr_u2031_.entrySet();
   }

   public sprcjq spr_uFE3C__u2530_/* $VF was: spr︼┰ */(String s) {
      return (sprcjq)this.spr_u2031_.get(s);
   }

   public void spr_u222D__u2530_/* $VF was: spr∭┰ */(String s, Boolean obool) {
      this.spr_u215D__u2531_/* $VF was: spr⅝┱ */(s, obool == null ? sprqiq.spr_u2031_ : new sprpcq(obool));
   }

   public boolean spr_u3180__u2531_/* $VF was: sprㆀ┱ */(String s) {
      return this.spr_u2031_.containsKey(s);
   }
}
