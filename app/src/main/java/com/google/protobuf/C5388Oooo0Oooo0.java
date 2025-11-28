package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.UByte;

/* renamed from: com.google.protobuf.Oooo0ƜOooo0भƜ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5388Oooo0Oooo0 extends ByteString {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    /* renamed from: com.google.protobuf.Oooo0ƜOooo0भƜ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements Iterator {
        private final ArrayDeque<C5388Oooo0Oooo0> breadCrumbs;
        private ByteString.O0OOoO0OOo next;

        public /* synthetic */ oOoOoOoO(ByteString byteString, C5389oOooOoOooO c5389oOooOoOooO) {
            this(byteString);
        }

        private ByteString.O0OOoO0OOo getLeafByLeft(ByteString byteString) {
            while (byteString instanceof C5388Oooo0Oooo0) {
                C5388Oooo0Oooo0 c5388Oooo0Oooo0 = (C5388Oooo0Oooo0) byteString;
                this.breadCrumbs.push(c5388Oooo0Oooo0);
                byteString = c5388Oooo0Oooo0.left;
            }
            return (ByteString.O0OOoO0OOo) byteString;
        }

        private ByteString.O0OOoO0OOo getNextNonEmptyLeaf() {
            ByteString.O0OOoO0OOo leafByLeft;
            do {
                ArrayDeque<C5388Oooo0Oooo0> arrayDeque = this.breadCrumbs;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByLeft = getLeafByLeft(this.breadCrumbs.pop().right);
            } while (leafByLeft.isEmpty());
            return leafByLeft;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private oOoOoOoO(ByteString byteString) {
            if (!(byteString instanceof C5388Oooo0Oooo0)) {
                this.breadCrumbs = null;
                this.next = (ByteString.O0OOoO0OOo) byteString;
                return;
            }
            C5388Oooo0Oooo0 c5388Oooo0Oooo0 = (C5388Oooo0Oooo0) byteString;
            ArrayDeque<C5388Oooo0Oooo0> arrayDeque = new ArrayDeque<>(c5388Oooo0Oooo0.getTreeDepth());
            this.breadCrumbs = arrayDeque;
            arrayDeque.push(c5388Oooo0Oooo0);
            this.next = getLeafByLeft(c5388Oooo0Oooo0.left);
        }

        @Override // java.util.Iterator
        public ByteString.O0OOoO0OOo next() {
            ByteString.O0OOoO0OOo o0OOoO0OOo = this.next;
            if (o0OOoO0OOo == null) {
                throw new NoSuchElementException();
            }
            this.next = getNextNonEmptyLeaf();
            return o0OOoO0OOo;
        }
    }

    /* renamed from: com.google.protobuf.Oooo0ƜOooo0भƜ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5389oOooOoOooO extends ByteString.oOoOoOoO {
        ByteString.ByteIterator current = nextPiece();
        final oOoOoOoO pieces;

        public C5389oOooOoOooO() {
            this.pieces = new oOoOoOoO(C5388Oooo0Oooo0.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.protobuf.ByteString$ByteIterator] */
        private ByteString.ByteIterator nextPiece() {
            if (this.pieces.hasNext()) {
                return this.pieces.next().iterator2();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current != null;
        }

        @Override // com.google.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            ByteString.ByteIterator byteIterator = this.current;
            if (byteIterator == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = byteIterator.nextByte();
            if (!this.current.hasNext()) {
                this.current = nextPiece();
            }
            return bNextByte;
        }
    }

    public /* synthetic */ C5388Oooo0Oooo0(ByteString byteString, ByteString byteString2, C5389oOooOoOooO c5389oOooOoOooO) {
        this(byteString, byteString2);
    }

    public static ByteString concatenate(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return concatenateBytes(byteString, byteString2);
        }
        if (byteString instanceof C5388Oooo0Oooo0) {
            C5388Oooo0Oooo0 c5388Oooo0Oooo0 = (C5388Oooo0Oooo0) byteString;
            if (c5388Oooo0Oooo0.right.size() + byteString2.size() < 128) {
                return new C5388Oooo0Oooo0(c5388Oooo0Oooo0.left, concatenateBytes(c5388Oooo0Oooo0.right, byteString2));
            }
            if (c5388Oooo0Oooo0.left.getTreeDepth() > c5388Oooo0Oooo0.right.getTreeDepth() && c5388Oooo0Oooo0.getTreeDepth() > byteString2.getTreeDepth()) {
                return new C5388Oooo0Oooo0(c5388Oooo0Oooo0.left, new C5388Oooo0Oooo0(c5388Oooo0Oooo0.right, byteString2));
            }
        }
        return size >= minLength(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1) ? new C5388Oooo0Oooo0(byteString, byteString2) : new C5390oOooooOooo(null).balance(byteString, byteString2);
    }

    private static ByteString concatenateBytes(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return ByteString.wrap(bArr);
    }

    private boolean equalsFragments(ByteString byteString) {
        C5389oOooOoOooO c5389oOooOoOooO = null;
        oOoOoOoO oooooooo = new oOoOoOoO(this, c5389oOooOoOooO);
        ByteString.O0OOoO0OOo o0OOoO0OOo = (ByteString.O0OOoO0OOo) oooooooo.next();
        oOoOoOoO oooooooo2 = new oOoOoOoO(byteString, c5389oOooOoOooO);
        ByteString.O0OOoO0OOo o0OOoO0OOo2 = (ByteString.O0OOoO0OOo) oooooooo2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = o0OOoO0OOo.size() - i;
            int size2 = o0OOoO0OOo2.size() - i2;
            int iMin = Math.min(size, size2);
            if (!(i == 0 ? o0OOoO0OOo.equalsRange(o0OOoO0OOo2, i2, iMin) : o0OOoO0OOo2.equalsRange(o0OOoO0OOo, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.totalLength;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i = 0;
                o0OOoO0OOo = (ByteString.O0OOoO0OOo) oooooooo.next();
            } else {
                i += iMin;
                o0OOoO0OOo = o0OOoO0OOo;
            }
            if (iMin == size2) {
                o0OOoO0OOo2 = (ByteString.O0OOoO0OOo) oooooooo2.next();
                i2 = 0;
            } else {
                i2 += iMin;
            }
        }
    }

    public static int minLength(int i) {
        int[] iArr = minLengthByDepth;
        if (i >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    public static C5388Oooo0Oooo0 newInstanceForTest(ByteString byteString, ByteString byteString2) {
        return new C5388Oooo0Oooo0(byteString, byteString2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        oOoOoOoO oooooooo = new oOoOoOoO(this, null);
        while (oooooooo.hasNext()) {
            arrayList.add(oooooooo.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i) {
        ByteString.checkIndex(i, this.totalLength);
        return internalByteAt(i);
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.google.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.leftLength;
        if (i4 <= i5) {
            this.left.copyToInternal(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.right.copyToInternal(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.left.copyToInternal(bArr, i, i2, i6);
            this.right.copyToInternal(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // com.google.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.totalLength != byteString.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int iPeekCachedHashCode = peekCachedHashCode();
        int iPeekCachedHashCode2 = byteString.peekCachedHashCode();
        if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
            return equalsFragments(byteString);
        }
        return false;
    }

    @Override // com.google.protobuf.ByteString
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.protobuf.ByteString
    public byte internalByteAt(int i) {
        int i2 = this.leftLength;
        return i < i2 ? this.left.internalByteAt(i) : this.right.internalByteAt(i - i2);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.google.protobuf.ByteString
    public CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance((Iterable<ByteBuffer>) asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new oOOoooOOoo();
    }

    @Override // com.google.protobuf.ByteString
    public int partialHash(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.leftLength;
        if (i4 <= i5) {
            return this.left.partialHash(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.right.partialHash(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.right.partialHash(this.left.partialHash(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.protobuf.ByteString
    public int partialIsValidUtf8(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.leftLength;
        if (i4 <= i5) {
            return this.left.partialIsValidUtf8(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.right.partialIsValidUtf8(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int i, int i2) {
        int iCheckRange = ByteString.checkRange(i, i2, this.totalLength);
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        if (iCheckRange == this.totalLength) {
            return this;
        }
        int i3 = this.leftLength;
        return i2 <= i3 ? this.left.substring(i, i2) : i >= i3 ? this.right.substring(i - i3, i2 - i3) : new C5388Oooo0Oooo0(this.left.substring(i), this.right.substring(0, i2 - this.leftLength));
    }

    @Override // com.google.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.google.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream, int i, int i2) throws IOException {
        int i3 = i + i2;
        int i4 = this.leftLength;
        if (i3 <= i4) {
            this.left.writeToInternal(outputStream, i, i2);
        } else {
            if (i >= i4) {
                this.right.writeToInternal(outputStream, i - i4, i2);
                return;
            }
            int i5 = i4 - i;
            this.left.writeToInternal(outputStream, i, i5);
            this.right.writeToInternal(outputStream, 0, i2 - i5);
        }
    }

    @Override // com.google.protobuf.ByteString
    public void writeToReverse(ByteOutput byteOutput) throws IOException {
        this.right.writeToReverse(byteOutput);
        this.left.writeToReverse(byteOutput);
    }

    /* renamed from: com.google.protobuf.Oooo0ƜOooo0भƜ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C5390oOooooOooo {
        private final ArrayDeque<ByteString> prefixesStack;

        private C5390oOooooOooo() {
            this.prefixesStack = new ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ByteString balance(ByteString byteString, ByteString byteString2) {
            doBalance(byteString);
            doBalance(byteString2);
            ByteString byteStringPop = this.prefixesStack.pop();
            while (!this.prefixesStack.isEmpty()) {
                byteStringPop = new C5388Oooo0Oooo0(this.prefixesStack.pop(), byteStringPop, null);
            }
            return byteStringPop;
        }

        private void doBalance(ByteString byteString) {
            if (byteString.isBalanced()) {
                insert(byteString);
                return;
            }
            if (byteString instanceof C5388Oooo0Oooo0) {
                C5388Oooo0Oooo0 c5388Oooo0Oooo0 = (C5388Oooo0Oooo0) byteString;
                doBalance(c5388Oooo0Oooo0.left);
                doBalance(c5388Oooo0Oooo0.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        private int getDepthBinForLength(int i) {
            int iBinarySearch = Arrays.binarySearch(C5388Oooo0Oooo0.minLengthByDepth, i);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void insert(ByteString byteString) {
            C5389oOooOoOooO c5389oOooOoOooO;
            int depthBinForLength = getDepthBinForLength(byteString.size());
            int iMinLength = C5388Oooo0Oooo0.minLength(depthBinForLength + 1);
            if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= iMinLength) {
                this.prefixesStack.push(byteString);
                return;
            }
            int iMinLength2 = C5388Oooo0Oooo0.minLength(depthBinForLength);
            ByteString byteStringPop = this.prefixesStack.pop();
            while (true) {
                c5389oOooOoOooO = null;
                if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= iMinLength2) {
                    break;
                } else {
                    byteStringPop = new C5388Oooo0Oooo0(this.prefixesStack.pop(), byteStringPop, c5389oOooOoOooO);
                }
            }
            C5388Oooo0Oooo0 c5388Oooo0Oooo0 = new C5388Oooo0Oooo0(byteStringPop, byteString, c5389oOooOoOooO);
            while (!this.prefixesStack.isEmpty()) {
                if (this.prefixesStack.peek().size() >= C5388Oooo0Oooo0.minLength(getDepthBinForLength(c5388Oooo0Oooo0.size()) + 1)) {
                    break;
                } else {
                    c5388Oooo0Oooo0 = new C5388Oooo0Oooo0(this.prefixesStack.pop(), c5388Oooo0Oooo0, c5389oOooOoOooO);
                }
            }
            this.prefixesStack.push(c5388Oooo0Oooo0);
        }

        public /* synthetic */ C5390oOooooOooo(C5389oOooOoOooO c5389oOooOoOooO) {
            this();
        }
    }

    private C5388Oooo0Oooo0(ByteString byteString, ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = size + byteString2.size();
        this.treeDepth = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new C5389oOooOoOooO();
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(ByteOutput byteOutput) throws IOException {
        this.left.writeTo(byteOutput);
        this.right.writeTo(byteOutput);
    }

    /* renamed from: com.google.protobuf.Oooo0ƜOooo0भƜ$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo extends InputStream {
        private ByteString.O0OOoO0OOo currentPiece;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int currentPieceSize;
        private int mark;
        private oOoOoOoO pieceIterator;

        public oOOoooOOoo() {
            initialize();
        }

        private void advanceIfCurrentPieceFullyRead() {
            if (this.currentPiece != null) {
                int i = this.currentPieceIndex;
                int i2 = this.currentPieceSize;
                if (i == i2) {
                    this.currentPieceOffsetInRope += i2;
                    this.currentPieceIndex = 0;
                    if (!this.pieceIterator.hasNext()) {
                        this.currentPiece = null;
                        this.currentPieceSize = 0;
                    } else {
                        ByteString.O0OOoO0OOo next = this.pieceIterator.next();
                        this.currentPiece = next;
                        this.currentPieceSize = next.size();
                    }
                }
            }
        }

        private int availableInternal() {
            return C5388Oooo0Oooo0.this.size() - (this.currentPieceOffsetInRope + this.currentPieceIndex);
        }

        private void initialize() {
            oOoOoOoO oooooooo = new oOoOoOoO(C5388Oooo0Oooo0.this, null);
            this.pieceIterator = oooooooo;
            ByteString.O0OOoO0OOo next = oooooooo.next();
            this.currentPiece = next;
            this.currentPieceSize = next.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
        }

        private int readSkipInternal(byte[] bArr, int i, int i2) {
            int i3 = i2;
            while (i3 > 0) {
                advanceIfCurrentPieceFullyRead();
                if (this.currentPiece == null) {
                    break;
                }
                int iMin = Math.min(this.currentPieceSize - this.currentPieceIndex, i3);
                if (bArr != null) {
                    this.currentPiece.copyTo(bArr, this.currentPieceIndex, i, iMin);
                    i += iMin;
                }
                this.currentPieceIndex += iMin;
                i3 -= iMin;
            }
            return i2 - i3;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return availableInternal();
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            bArr.getClass();
            if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            int skipInternal = readSkipInternal(bArr, i, i2);
            if (skipInternal != 0) {
                return skipInternal;
            }
            if (i2 > 0 || availableInternal() == 0) {
                return -1;
            }
            return skipInternal;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            initialize();
            readSkipInternal(null, 0, this.mark);
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (j < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j > 2147483647L) {
                j = 2147483647L;
            }
            return readSkipInternal(null, 0, (int) j);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            advanceIfCurrentPieceFullyRead();
            ByteString.O0OOoO0OOo o0OOoO0OOo = this.currentPiece;
            if (o0OOoO0OOo == null) {
                return -1;
            }
            int i = this.currentPieceIndex;
            this.currentPieceIndex = i + 1;
            return o0OOoO0OOo.byteAt(i) & UByte.MAX_VALUE;
        }
    }
}
