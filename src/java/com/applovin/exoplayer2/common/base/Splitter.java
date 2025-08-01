/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  com.applovin.exoplayer2.common.base.b
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 */
package com.applovin.exoplayer2.common.base;

import com.applovin.exoplayer2.common.base.CharMatcher;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class Splitter {
    private final int limit;
    private final boolean omitEmptyStrings;
    private final b strategy;
    private final CharMatcher trimmer;

    private Splitter(b b2) {
        this(b2, false, CharMatcher.none(), Integer.MAX_VALUE);
    }

    private Splitter(b b2, boolean bl, CharMatcher charMatcher, int n2) {
        this.strategy = b2;
        this.omitEmptyStrings = bl;
        this.trimmer = charMatcher;
        this.limit = n2;
    }

    public static Splitter fixedLength(int n2) {
        boolean bl = n2 > 0;
        Preconditions.checkArgument((boolean)bl, (Object)"The length may not be less than 1");
        return new Splitter(new b(){

            public a a(Splitter splitter, CharSequence charSequence) {
                return new a(splitter, charSequence){

                    @Override
                    public int a(int n2) {
                        int n3 = n2 + a;
                        if (n3 < this.b.length()) {
                            return n3;
                        }
                        return -1;
                    }

                    @Override
                    public int b(int n2) {
                        return n2;
                    }
                };
            }

            public /* synthetic */ Iterator b(Splitter splitter, CharSequence charSequence) {
                return this.a(splitter, charSequence);
            }

        });
    }

    public static Splitter on(char c2) {
        return Splitter.on(CharMatcher.is(c2));
    }

    public static Splitter on(CharMatcher charMatcher) {
        Preconditions.checkNotNull((Object)charMatcher);
        return new Splitter(new b(){

            public a a(Splitter splitter, CharSequence charSequence) {
                return new a(splitter, charSequence){

                    @Override
                    int a(int n2) {
                        return CharMatcher.this.indexIn(this.b, n2);
                    }

                    @Override
                    int b(int n2) {
                        return n2 + 1;
                    }
                };
            }

            public /* synthetic */ Iterator b(Splitter splitter, CharSequence charSequence) {
                return this.a(splitter, charSequence);
            }

        });
    }

    public static Splitter on(String string2) {
        boolean bl = string2.length() != 0;
        Preconditions.checkArgument((boolean)bl, (Object)"The separator may not be the empty string.");
        if (string2.length() == 1) {
            return Splitter.on(string2.charAt(0));
        }
        return new Splitter(new b(){

            public a a(Splitter splitter, CharSequence charSequence) {
                return new a(splitter, charSequence){

                    @Override
                    public int a(int n2) {
                        int n3 = String.this.length();
                        int n4 = this.b.length() - n3;
                        block0 : while (n2 <= n4) {
                            for (int i2 = 0; i2 < n3; ++i2) {
                                if (this.b.charAt(i2 + n2) == String.this.charAt(i2)) continue;
                                ++n2;
                                continue block0;
                            }
                            return n2;
                        }
                        return -1;
                    }

                    @Override
                    public int b(int n2) {
                        return n2 + String.this.length();
                    }
                };
            }

            public /* synthetic */ Iterator b(Splitter splitter, CharSequence charSequence) {
                return this.a(splitter, charSequence);
            }

        });
    }

    private Iterator<String> splittingIterator(CharSequence charSequence) {
        return this.strategy.b(this, charSequence);
    }

    public Splitter limit(int n2) {
        boolean bl = n2 > 0;
        Preconditions.checkArgument((boolean)bl, (String)"must be greater than zero: %s", (int)n2);
        return new Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, n2);
    }

    public Splitter omitEmptyStrings() {
        return new Splitter(this.strategy, true, this.trimmer, this.limit);
    }

    public List<String> splitToList(CharSequence charSequence) {
        Preconditions.checkNotNull((Object)charSequence);
        Iterator<String> iterator = this.splittingIterator(charSequence);
        ArrayList arrayList = new ArrayList();
        while (iterator.hasNext()) {
            arrayList.add((Object)((String)iterator.next()));
        }
        return Collections.unmodifiableList((List)arrayList);
    }

    public Splitter trimResults() {
        return this.trimResults(CharMatcher.whitespace());
    }

    public Splitter trimResults(CharMatcher charMatcher) {
        Preconditions.checkNotNull((Object)charMatcher);
        return new Splitter(this.strategy, this.omitEmptyStrings, charMatcher, this.limit);
    }

    private static abstract class a
    extends com.applovin.exoplayer2.common.base.b<String> {
        final CharSequence b;
        final CharMatcher c;
        final boolean d;
        int e = 0;
        int f;

        protected a(Splitter splitter, CharSequence charSequence) {
            this.c = splitter.trimmer;
            this.d = splitter.omitEmptyStrings;
            this.f = splitter.limit;
            this.b = charSequence;
        }

        abstract int a(int var1);

        protected /* synthetic */ Object a() {
            return this.c();
        }

        abstract int b(int var1);

        protected String c() {
            int n2;
            int n3 = this.e;
            while ((n2 = this.e) != -1) {
                int n4 = this.a(n2);
                if (n4 == -1) {
                    n4 = this.b.length();
                    this.e = -1;
                } else {
                    this.e = this.b(n4);
                }
                int n5 = this.e;
                if (n5 == n3) {
                    int n6;
                    this.e = n6 = n5 + 1;
                    if (n6 <= this.b.length()) continue;
                    this.e = -1;
                    continue;
                }
                while (n3 < n4 && this.c.matches(this.b.charAt(n3))) {
                    ++n3;
                }
                while (n4 > n3 && this.c.matches(this.b.charAt(n4 - 1))) {
                    --n4;
                }
                if (this.d && n3 == n4) {
                    n3 = this.e;
                    continue;
                }
                int n7 = this.f;
                if (n7 == 1) {
                    this.e = -1;
                    for (n4 = this.b.length(); n4 > n3 && this.c.matches(this.b.charAt(n4 - 1)); --n4) {
                    }
                } else {
                    this.f = n7 - 1;
                }
                return this.b.subSequence(n3, n4).toString();
            }
            return (String)this.b();
        }
    }

    private static interface b {
        public Iterator<String> b(Splitter var1, CharSequence var2);
    }

}

