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
package com.tencentcloudapi.tdmq.v20200217.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExportRocketMQMessageDetailResponse extends AbstractModel {

    /**
    * <p>消息id</p>
    */
    @SerializedName("MsgId")
    @Expose
    private String MsgId;

    /**
    * <p>消息生成时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BornTimestamp")
    @Expose
    private Long BornTimestamp;

    /**
    * <p>消息存储时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StoreTimestamp")
    @Expose
    private Long StoreTimestamp;

    /**
    * <p>消息生产客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BornHost")
    @Expose
    private String BornHost;

    /**
    * <p>消息Tag</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MsgTag")
    @Expose
    private String MsgTag;

    /**
    * <p>消息Key</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MsgKey")
    @Expose
    private String MsgKey;

    /**
    * <p>消息属性</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Properties")
    @Expose
    private String Properties;

    /**
    * <p>消息重试次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ReConsumeTimes")
    @Expose
    private Long ReConsumeTimes;

    /**
    * <p>Base64编码格式字符串</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MsgBody")
    @Expose
    private String MsgBody;

    /**
    * <p>消息内容的CRC32 Code</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MsgBodyCRC")
    @Expose
    private Long MsgBodyCRC;

    /**
    * <p>消息体大小（单位K）<br>当大于2048时不返回消息</p>
    */
    @SerializedName("MsgBodySize")
    @Expose
    private Long MsgBodySize;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>消息id</p> 
     * @return MsgId <p>消息id</p>
     */
    public String getMsgId() {
        return this.MsgId;
    }

    /**
     * Set <p>消息id</p>
     * @param MsgId <p>消息id</p>
     */
    public void setMsgId(String MsgId) {
        this.MsgId = MsgId;
    }

    /**
     * Get <p>消息生成时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BornTimestamp <p>消息生成时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBornTimestamp() {
        return this.BornTimestamp;
    }

    /**
     * Set <p>消息生成时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BornTimestamp <p>消息生成时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBornTimestamp(Long BornTimestamp) {
        this.BornTimestamp = BornTimestamp;
    }

    /**
     * Get <p>消息存储时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StoreTimestamp <p>消息存储时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getStoreTimestamp() {
        return this.StoreTimestamp;
    }

    /**
     * Set <p>消息存储时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StoreTimestamp <p>消息存储时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStoreTimestamp(Long StoreTimestamp) {
        this.StoreTimestamp = StoreTimestamp;
    }

    /**
     * Get <p>消息生产客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BornHost <p>消息生产客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBornHost() {
        return this.BornHost;
    }

    /**
     * Set <p>消息生产客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BornHost <p>消息生产客户端地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBornHost(String BornHost) {
        this.BornHost = BornHost;
    }

    /**
     * Get <p>消息Tag</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MsgTag <p>消息Tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMsgTag() {
        return this.MsgTag;
    }

    /**
     * Set <p>消息Tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MsgTag <p>消息Tag</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMsgTag(String MsgTag) {
        this.MsgTag = MsgTag;
    }

    /**
     * Get <p>消息Key</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MsgKey <p>消息Key</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMsgKey() {
        return this.MsgKey;
    }

    /**
     * Set <p>消息Key</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MsgKey <p>消息Key</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMsgKey(String MsgKey) {
        this.MsgKey = MsgKey;
    }

    /**
     * Get <p>消息属性</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Properties <p>消息属性</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProperties() {
        return this.Properties;
    }

    /**
     * Set <p>消息属性</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Properties <p>消息属性</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProperties(String Properties) {
        this.Properties = Properties;
    }

    /**
     * Get <p>消息重试次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ReConsumeTimes <p>消息重试次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getReConsumeTimes() {
        return this.ReConsumeTimes;
    }

    /**
     * Set <p>消息重试次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ReConsumeTimes <p>消息重试次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReConsumeTimes(Long ReConsumeTimes) {
        this.ReConsumeTimes = ReConsumeTimes;
    }

    /**
     * Get <p>Base64编码格式字符串</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MsgBody <p>Base64编码格式字符串</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMsgBody() {
        return this.MsgBody;
    }

    /**
     * Set <p>Base64编码格式字符串</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MsgBody <p>Base64编码格式字符串</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMsgBody(String MsgBody) {
        this.MsgBody = MsgBody;
    }

    /**
     * Get <p>消息内容的CRC32 Code</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MsgBodyCRC <p>消息内容的CRC32 Code</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMsgBodyCRC() {
        return this.MsgBodyCRC;
    }

    /**
     * Set <p>消息内容的CRC32 Code</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MsgBodyCRC <p>消息内容的CRC32 Code</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMsgBodyCRC(Long MsgBodyCRC) {
        this.MsgBodyCRC = MsgBodyCRC;
    }

    /**
     * Get <p>消息体大小（单位K）<br>当大于2048时不返回消息</p> 
     * @return MsgBodySize <p>消息体大小（单位K）<br>当大于2048时不返回消息</p>
     */
    public Long getMsgBodySize() {
        return this.MsgBodySize;
    }

    /**
     * Set <p>消息体大小（单位K）<br>当大于2048时不返回消息</p>
     * @param MsgBodySize <p>消息体大小（单位K）<br>当大于2048时不返回消息</p>
     */
    public void setMsgBodySize(Long MsgBodySize) {
        this.MsgBodySize = MsgBodySize;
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

    public ExportRocketMQMessageDetailResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportRocketMQMessageDetailResponse(ExportRocketMQMessageDetailResponse source) {
        if (source.MsgId != null) {
            this.MsgId = new String(source.MsgId);
        }
        if (source.BornTimestamp != null) {
            this.BornTimestamp = new Long(source.BornTimestamp);
        }
        if (source.StoreTimestamp != null) {
            this.StoreTimestamp = new Long(source.StoreTimestamp);
        }
        if (source.BornHost != null) {
            this.BornHost = new String(source.BornHost);
        }
        if (source.MsgTag != null) {
            this.MsgTag = new String(source.MsgTag);
        }
        if (source.MsgKey != null) {
            this.MsgKey = new String(source.MsgKey);
        }
        if (source.Properties != null) {
            this.Properties = new String(source.Properties);
        }
        if (source.ReConsumeTimes != null) {
            this.ReConsumeTimes = new Long(source.ReConsumeTimes);
        }
        if (source.MsgBody != null) {
            this.MsgBody = new String(source.MsgBody);
        }
        if (source.MsgBodyCRC != null) {
            this.MsgBodyCRC = new Long(source.MsgBodyCRC);
        }
        if (source.MsgBodySize != null) {
            this.MsgBodySize = new Long(source.MsgBodySize);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MsgId", this.MsgId);
        this.setParamSimple(map, prefix + "BornTimestamp", this.BornTimestamp);
        this.setParamSimple(map, prefix + "StoreTimestamp", this.StoreTimestamp);
        this.setParamSimple(map, prefix + "BornHost", this.BornHost);
        this.setParamSimple(map, prefix + "MsgTag", this.MsgTag);
        this.setParamSimple(map, prefix + "MsgKey", this.MsgKey);
        this.setParamSimple(map, prefix + "Properties", this.Properties);
        this.setParamSimple(map, prefix + "ReConsumeTimes", this.ReConsumeTimes);
        this.setParamSimple(map, prefix + "MsgBody", this.MsgBody);
        this.setParamSimple(map, prefix + "MsgBodyCRC", this.MsgBodyCRC);
        this.setParamSimple(map, prefix + "MsgBodySize", this.MsgBodySize);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

