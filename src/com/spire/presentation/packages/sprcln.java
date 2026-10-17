package com.spire.presentation.packages;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

@sprtea
public class sprcln implements sprxt {
   private boolean spr_u2026_;
   private Pointer spr_u203C_ = Pointer.NULL;
   private boolean spr_u201D_;
   private static ConcurrentHashMap<Long, Pointer> spr_u2031_ = new ConcurrentHashMap<>();

   public void spr_u2122__u2507_/* $VF was: spr™┇ */(Pointer pointer) {
      this.spr_u203C_ = pointer;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u2026_) {
         this.spr_u2026_ = true;
         if (i) {
            this.spr_u00A7__u2506_/* $VF was: spr§┆ */();
            if (this.spr_u201D_) {
            }
         }
      }
   }

   public static Pointer spr_u06E9__u2507_/* $VF was: spr۩┇ */(Structure[] astructure) {
      int i = 0;
      i = astructure.length > 0 ? astructure[0].size() : 0;
      Memory memory = new Memory(i * astructure.length);

      int j;
      for (int k = j = 0; k < astructure.length; k = j) {
         Structure structure = astructure[j];
         structure.write();
         long l = j * i;
         byte[] abyte = structure.getPointer().getByteArray(0L, i);
         j++;
         memory.write(l, abyte, 0, i);
      }

      return memory;
   }

   public static Pointer spr_u250A__u2506_/* $VF was: spr┊┆ */(String[] astring) {
      int i = 0;
      String[] astring1 = astring;
      int j = astring.length;

      int k;
      for (int i2 = k = 0; i2 < j; i2 = k) {
         String s = astring1[k];
         int j2 = s.length();
         k++;
         i += j2 + 1;
      }

      Memory memory = new Memory(i);
      long j1 = 0L;
      String[] astring2 = astring;
      int l = astring.length;

      int i1;
      for (int k1 = i1 = 0; k1 < l; k1 = i1) {
         String s1 = astring2[i1];
         memory.setString(j1, s1);
         int l1 = s1.length() + 1;
         i1++;
         j1 += l1;
      }

      return memory.getPointer(0L);
   }

   public void spr_u00A7__u2506_/* $VF was: spr§┆ */() {
   }

   public Pointer spr_u2157__u00AC_/* $VF was: spr⅗¬ */() {
      return this.spr_u203C_;
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public sprcln(Pointer pointer, boolean i) {
      this.spr_u2122__u2507_/* $VF was: spr™┇ */(pointer);
      this.spr_u201D_ = (boolean)i;
   }

   public sprcln(Pointer pointer) {
      this.spr_u2122__u2507_/* $VF was: spr™┇ */(pointer);
      this.spr_u201D_ = true;
   }

   public static void spr_u2534__u2506_/* $VF was: spr┴┆ */(Long olong, Pointer pointer) {
      if (!spr_u2031_.containsKey(olong)) {
         spr_u2031_.put(olong, pointer);
      }
   }

   public static void spr_u257C__u2506_/* $VF was: spr╼┆ */() {
      if (spr_u2031_.size() != 0) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = spr_u2031_.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            Pointer.nativeValue((Pointer)((Entry)iterator.next()).getValue(), 0L);
         }

         spr_u2031_.clear();
      }
   }

   public static Pointer spr_u2121__u2505_/* $VF was: spr℡┅ */(String s) {
      Memory memory;
      (memory = new Memory(s.length() * Native.getNativeSize(char.class))).write(0L, s.toCharArray(), 0, s.toCharArray().length);
      return memory;
   }
}
