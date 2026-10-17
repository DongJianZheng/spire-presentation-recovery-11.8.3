package com.spire.presentation.packages;

@sprrsa
public final class sprpzja<TKey, TValue> implements sprgy<TValue>, sprqq<TValue> {
   private sprtyo<TKey, TValue> spr_u2031_;

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public void spr_u3028__u00AC_(java.lang.Object bridgeArgument0) {
      TValue object = (TValue) bridgeArgument0;

      throw new sprmmia(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("TgI|\u0000fS/A/RjAk\r`NcY/C`LcElTfOa"));
   }

   @Override
   public void clear() {
      throw new sprmmia(sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("D`Y{\u0010aC(Q(BmQl\u001dg^dI(Sg\\dUkDa_f"));
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      sprtyo.spr_u2519__u251E_/* $VF was: spr┙┞ */(this.spr_u2031_, sprvvja, i);
      sprtyo.spr_u233A__u251E_/* $VF was: spr⌺┞ */(this.spr_u2031_, sprvvja, i, new sprbwja(this));
   }

   @Override
   public void spr_u2521__u00AC_(java.lang.Object[] bridgeArgument0, int i) {
      TValue[] aobject = (TValue[]) bridgeArgument0;

      sprtyo.spr_u2519__u251E_/* $VF was: spr┙┞ */(this.spr_u2031_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i);
      sprtyo.spr_u2530__u2525_/* $VF was: spr┰┥ */(this.spr_u2031_, aobject, i);
   }

   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return false;
   }

   public sprhgka<TKey, TValue> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprhgka<>(this.spr_u2031_);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return true;
   }

   public sprpzja(sprtyo<TKey, TValue> sprtyo) {
      if (sprtyo == null) {
         throw new sprkyja(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("DfC{I`NnRv"));
      }

      this.spr_u2031_ = sprtyo;
   }

   @Override
   public boolean spr_u251A__u00AC_(java.lang.Object bridgeArgument0) {
      TValue object = (TValue) bridgeArgument0;

      return this.spr_u2031_.spr_u2543__u2525_/* $VF was: spr╃┥ */((TValue)object);
   }

   @Override
   public boolean spr_u2527__u00AC_(java.lang.Object bridgeArgument0) {
      TValue object = (TValue) bridgeArgument0;

      throw new sprmmia(sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("D`Y{\u0010aC(Q(BmQl\u001dg^dI(Sg\\dUkDa_f"));
   }

   public Object spr_u2557__u2525_/* $VF was: spr╗┥ */() {
      return ((sprww)this.spr_u2031_).getSyncRoot();
   }
   @Override
   public sprtca<TValue> iterator() {
      return this.spr_u222D__u00AC_();
   }
}
