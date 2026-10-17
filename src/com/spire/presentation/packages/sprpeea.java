package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class sprpeea<K, V> extends LinkedHashMap<K, V> implements Map<K, V> {
   private float spr_u201D_;
   private int spr_u2031_ = 1000;

   public sprpeea(Map<? extends K, ? extends V> map, int i) {
      super(16, 0.75F, true);
      this.spr_u201D_ = 0.01F;
      this.spr_u3181__u2122_/* $VF was: sprㆁ™ */(i);
      this.putAll(map);
   }

   public int spr_u2505__u2534_/* $VF was: spr┅┴ */() {
      return this.spr_u2031_;
   }

   public void spr_u2555__u2121_/* $VF was: spr╕℡ */() {
      int i = (int)Math.max(this.size() * this.spr_u201D_, 1.0F);
      Iterator iterator = this.entrySet().iterator();
      int j = i;

      while (true) {
         i--;
         if (j <= 0 || !iterator.hasNext()) {
            return;
         }

         j = i;
         iterator.next();
         iterator.remove();
      }
   }

   @Override
   public boolean removeEldestEntry(Entry<K, V> entry) {
      if (this.size() >= this.spr_u2031_) {
         this.spr_u2555__u2121_/* $VF was: spr╕℡ */();
      }

      return false;
   }

   public sprpeea(Map<? extends K, ? extends V> map) {
      super(16, 0.75F, true);
      this.spr_u201D_ = 0.01F;
      this.putAll(map);
   }

   public float spr_u251D__u2121_/* $VF was: spr┝℡ */() {
      return this.spr_u201D_;
   }

   public void spr_u258E__u2121_/* $VF was: spr▎℡ */(float f) {
      if (!(f < 0.0F) && !(f >= 1.0F)) {
         this.spr_u201D_ = f;
      } else {
         throw new IllegalArgumentException(sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(45+| =%().f13/2|$9f>#(19#2flf=(8fm"));
      }
   }

   public void spr_u3181__u2122_/* $VF was: sprㆁ™ */(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(
            sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fD\u001a\u0005\u0011L\u0018@BH\u0017V\u0016\u0005\u0000@BU\rV\u000bQ\u000bS\u0007")
         );
      }

      sprpeea sprpeea = this;
      this.spr_u2031_ = i;

      while (sprpeea.size() > this.spr_u2031_) {
         sprpeea = this;
         this.spr_u2555__u2121_/* $VF was: spr╕℡ */();
      }
   }

   public sprpeea() {
      super(16, 0.75F, true);
      this.spr_u201D_ = 0.01F;
   }

   public sprpeea(int i) {
      super(16, 0.75F, true);
      this.spr_u201D_ = 0.01F;
      this.spr_u3181__u2122_/* $VF was: sprㆁ™ */(i);
   }
}
