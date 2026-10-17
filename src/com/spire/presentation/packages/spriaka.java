package com.spire.presentation.packages;

@sprrsa
public final class spriaka<TKey, TValue> implements sprgy<TKey>, sprqq<TKey> {
   private sprtyo<TKey, TValue> spr_u2031_;

   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return false;
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   public spriaka(sprtyo<TKey, TValue> sprtyo) {
      if (sprtyo == null) {
         throw new sprkyja(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u000ew\u0013}\bz\u0006f\u001e"));
      }

      this.spr_u2031_ = sprtyo;
   }

   @Override
   public void spr_u2521__u00AC_(java.lang.Object[] bridgeArgument0, int i) {
      TKey[] aobject = (TKey[]) bridgeArgument0;

      sprtyo.spr_u2519__u251E_/* $VF was: spr┙┞ */(this.spr_u2031_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i);
      sprtyo.spr_u2582__u2525_/* $VF was: spr▂┥ */(this.spr_u2031_, aobject, i);
   }

   @Override
   public boolean spr_u251A__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      return this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */((TKey)object);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return true;
   }

   @Override
   public void clear() {
      throw new sprmmia(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("L#Q8\u0018\"KkYkJ.Y/\u0015$V'Ak[$T'](L\"W%"));
   }

   public sprrvja<TKey, TValue> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprrvja<>(this.spr_u2031_);
   }

   @Override
   public void spr_u3028__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      throw new sprmmia(sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u000f}\u00144\u000egGuGf\u0002u\u00039\bz\u000bmGw\bx\u000bq\u0004`\u000e{\t"));
   }

   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return ((sprww)this.spr_u2031_).getSyncRoot();
   }

   @Override
   public boolean spr_u2527__u00AC_(java.lang.Object bridgeArgument0) {
      TKey object = (TKey) bridgeArgument0;

      throw new sprmmia(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("L#Q8\u0018\"KkYkJ.Y/\u0015$V'Ak[$T'](L\"W%"));
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      sprtyo.spr_u2519__u251E_/* $VF was: spr┙┞ */(this.spr_u2031_, sprvvja, i);
      sprtyo.spr_u233A__u251E_/* $VF was: spr⌺┞ */(this.spr_u2031_, sprvvja, i, new sprpvja(this));
   }
   @Override
   public sprtca<TKey> iterator() {
      return this.spr_u222D__u00AC_();
   }
}
