/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.kms.v20190118.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DecryptResponse extends AbstractModel {

    /**
    * <p>CMK的全局唯一标识</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>若调用时未提供 EncryptionPublicKey，该字段值为 Base64 编码的明文，需进行 Base64 解码以获取明文。<br>若调用时提供了 EncryptionPublicKey，则该字段值为使用 EncryptionPublicKey 公钥进行非对称加密后的 Base64 编码的密文。需在 Base64 解码后，使用用户上传的公钥对应的私钥进行进一步解密，以获取明文。</p>
    */
    @SerializedName("Plaintext")
    @Expose
    private String Plaintext;

    /**
    * <p>ML-KEM 封装密文的 Base64 编码，用于接收方解封装共享密钥。</p>
    */
    @SerializedName("KemCiphertext")
    @Expose
    private String KemCiphertext;

    /**
    * <p>实际使用的 ML-KEM 算法（ML_KEM_768 或 ML_KEM_1024）。</p>
    */
    @SerializedName("KemAlgorithm")
    @Expose
    private String KemAlgorithm;

    /**
    * <p>ML-KEM 交付时实际用于加密返回数据的算法（AES_256_GCM 或 SM4_GCM）。</p>
    */
    @SerializedName("DekWrapAlgorithm")
    @Expose
    private String DekWrapAlgorithm;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>CMK的全局唯一标识</p> 
     * @return KeyId <p>CMK的全局唯一标识</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>CMK的全局唯一标识</p>
     * @param KeyId <p>CMK的全局唯一标识</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>若调用时未提供 EncryptionPublicKey，该字段值为 Base64 编码的明文，需进行 Base64 解码以获取明文。<br>若调用时提供了 EncryptionPublicKey，则该字段值为使用 EncryptionPublicKey 公钥进行非对称加密后的 Base64 编码的密文。需在 Base64 解码后，使用用户上传的公钥对应的私钥进行进一步解密，以获取明文。</p> 
     * @return Plaintext <p>若调用时未提供 EncryptionPublicKey，该字段值为 Base64 编码的明文，需进行 Base64 解码以获取明文。<br>若调用时提供了 EncryptionPublicKey，则该字段值为使用 EncryptionPublicKey 公钥进行非对称加密后的 Base64 编码的密文。需在 Base64 解码后，使用用户上传的公钥对应的私钥进行进一步解密，以获取明文。</p>
     */
    public String getPlaintext() {
        return this.Plaintext;
    }

    /**
     * Set <p>若调用时未提供 EncryptionPublicKey，该字段值为 Base64 编码的明文，需进行 Base64 解码以获取明文。<br>若调用时提供了 EncryptionPublicKey，则该字段值为使用 EncryptionPublicKey 公钥进行非对称加密后的 Base64 编码的密文。需在 Base64 解码后，使用用户上传的公钥对应的私钥进行进一步解密，以获取明文。</p>
     * @param Plaintext <p>若调用时未提供 EncryptionPublicKey，该字段值为 Base64 编码的明文，需进行 Base64 解码以获取明文。<br>若调用时提供了 EncryptionPublicKey，则该字段值为使用 EncryptionPublicKey 公钥进行非对称加密后的 Base64 编码的密文。需在 Base64 解码后，使用用户上传的公钥对应的私钥进行进一步解密，以获取明文。</p>
     */
    public void setPlaintext(String Plaintext) {
        this.Plaintext = Plaintext;
    }

    /**
     * Get <p>ML-KEM 封装密文的 Base64 编码，用于接收方解封装共享密钥。</p> 
     * @return KemCiphertext <p>ML-KEM 封装密文的 Base64 编码，用于接收方解封装共享密钥。</p>
     */
    public String getKemCiphertext() {
        return this.KemCiphertext;
    }

    /**
     * Set <p>ML-KEM 封装密文的 Base64 编码，用于接收方解封装共享密钥。</p>
     * @param KemCiphertext <p>ML-KEM 封装密文的 Base64 编码，用于接收方解封装共享密钥。</p>
     */
    public void setKemCiphertext(String KemCiphertext) {
        this.KemCiphertext = KemCiphertext;
    }

    /**
     * Get <p>实际使用的 ML-KEM 算法（ML_KEM_768 或 ML_KEM_1024）。</p> 
     * @return KemAlgorithm <p>实际使用的 ML-KEM 算法（ML_KEM_768 或 ML_KEM_1024）。</p>
     */
    public String getKemAlgorithm() {
        return this.KemAlgorithm;
    }

    /**
     * Set <p>实际使用的 ML-KEM 算法（ML_KEM_768 或 ML_KEM_1024）。</p>
     * @param KemAlgorithm <p>实际使用的 ML-KEM 算法（ML_KEM_768 或 ML_KEM_1024）。</p>
     */
    public void setKemAlgorithm(String KemAlgorithm) {
        this.KemAlgorithm = KemAlgorithm;
    }

    /**
     * Get <p>ML-KEM 交付时实际用于加密返回数据的算法（AES_256_GCM 或 SM4_GCM）。</p> 
     * @return DekWrapAlgorithm <p>ML-KEM 交付时实际用于加密返回数据的算法（AES_256_GCM 或 SM4_GCM）。</p>
     */
    public String getDekWrapAlgorithm() {
        return this.DekWrapAlgorithm;
    }

    /**
     * Set <p>ML-KEM 交付时实际用于加密返回数据的算法（AES_256_GCM 或 SM4_GCM）。</p>
     * @param DekWrapAlgorithm <p>ML-KEM 交付时实际用于加密返回数据的算法（AES_256_GCM 或 SM4_GCM）。</p>
     */
    public void setDekWrapAlgorithm(String DekWrapAlgorithm) {
        this.DekWrapAlgorithm = DekWrapAlgorithm;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DecryptResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DecryptResponse(DecryptResponse source) {
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.Plaintext != null) {
            this.Plaintext = new String(source.Plaintext);
        }
        if (source.KemCiphertext != null) {
            this.KemCiphertext = new String(source.KemCiphertext);
        }
        if (source.KemAlgorithm != null) {
            this.KemAlgorithm = new String(source.KemAlgorithm);
        }
        if (source.DekWrapAlgorithm != null) {
            this.DekWrapAlgorithm = new String(source.DekWrapAlgorithm);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "Plaintext", this.Plaintext);
        this.setParamSimple(map, prefix + "KemCiphertext", this.KemCiphertext);
        this.setParamSimple(map, prefix + "KemAlgorithm", this.KemAlgorithm);
        this.setParamSimple(map, prefix + "DekWrapAlgorithm", this.DekWrapAlgorithm);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

