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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SessionConfig extends AbstractModel {

    /**
    * <p>session 来源，三选一：&#39;HEADER&#39;, &#39;COOKIE&#39;, &#39;QUERY_STRING&#39;</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SessionSource")
    @Expose
    private String SessionSource;

    /**
    * <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SessionName")
    @Expose
    private String SessionName;

    /**
    * <p>最大并发会话数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MaximumConcurrencySessionPerInstance")
    @Expose
    private Long MaximumConcurrencySessionPerInstance;

    /**
    * <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MaximumTTLInSeconds")
    @Expose
    private Long MaximumTTLInSeconds;

    /**
    * <p>空闲时长</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MaximumIdleTimeInSeconds")
    @Expose
    private Long MaximumIdleTimeInSeconds;

    /**
    * <p>session 对应的路径信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SessionPath")
    @Expose
    private String SessionPath;

    /**
    * <p>自动销毁 FATAL、自动暂停PAUSE， 只有启动安全隔离的时候才会有</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IdleTimeoutStrategy")
    @Expose
    private String IdleTimeoutStrategy;

    /**
     * Get <p>session 来源，三选一：&#39;HEADER&#39;, &#39;COOKIE&#39;, &#39;QUERY_STRING&#39;</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SessionSource <p>session 来源，三选一：&#39;HEADER&#39;, &#39;COOKIE&#39;, &#39;QUERY_STRING&#39;</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSessionSource() {
        return this.SessionSource;
    }

    /**
     * Set <p>session 来源，三选一：&#39;HEADER&#39;, &#39;COOKIE&#39;, &#39;QUERY_STRING&#39;</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SessionSource <p>session 来源，三选一：&#39;HEADER&#39;, &#39;COOKIE&#39;, &#39;QUERY_STRING&#39;</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSessionSource(String SessionSource) {
        this.SessionSource = SessionSource;
    }

    /**
     * Get <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SessionName <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSessionName() {
        return this.SessionName;
    }

    /**
     * Set <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SessionName <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSessionName(String SessionName) {
        this.SessionName = SessionName;
    }

    /**
     * Get <p>最大并发会话数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MaximumConcurrencySessionPerInstance <p>最大并发会话数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMaximumConcurrencySessionPerInstance() {
        return this.MaximumConcurrencySessionPerInstance;
    }

    /**
     * Set <p>最大并发会话数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MaximumConcurrencySessionPerInstance <p>最大并发会话数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMaximumConcurrencySessionPerInstance(Long MaximumConcurrencySessionPerInstance) {
        this.MaximumConcurrencySessionPerInstance = MaximumConcurrencySessionPerInstance;
    }

    /**
     * Get <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MaximumTTLInSeconds <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMaximumTTLInSeconds() {
        return this.MaximumTTLInSeconds;
    }

    /**
     * Set <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MaximumTTLInSeconds <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMaximumTTLInSeconds(Long MaximumTTLInSeconds) {
        this.MaximumTTLInSeconds = MaximumTTLInSeconds;
    }

    /**
     * Get <p>空闲时长</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MaximumIdleTimeInSeconds <p>空闲时长</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMaximumIdleTimeInSeconds() {
        return this.MaximumIdleTimeInSeconds;
    }

    /**
     * Set <p>空闲时长</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MaximumIdleTimeInSeconds <p>空闲时长</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMaximumIdleTimeInSeconds(Long MaximumIdleTimeInSeconds) {
        this.MaximumIdleTimeInSeconds = MaximumIdleTimeInSeconds;
    }

    /**
     * Get <p>session 对应的路径信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SessionPath <p>session 对应的路径信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSessionPath() {
        return this.SessionPath;
    }

    /**
     * Set <p>session 对应的路径信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SessionPath <p>session 对应的路径信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSessionPath(String SessionPath) {
        this.SessionPath = SessionPath;
    }

    /**
     * Get <p>自动销毁 FATAL、自动暂停PAUSE， 只有启动安全隔离的时候才会有</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IdleTimeoutStrategy <p>自动销毁 FATAL、自动暂停PAUSE， 只有启动安全隔离的时候才会有</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIdleTimeoutStrategy() {
        return this.IdleTimeoutStrategy;
    }

    /**
     * Set <p>自动销毁 FATAL、自动暂停PAUSE， 只有启动安全隔离的时候才会有</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IdleTimeoutStrategy <p>自动销毁 FATAL、自动暂停PAUSE， 只有启动安全隔离的时候才会有</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIdleTimeoutStrategy(String IdleTimeoutStrategy) {
        this.IdleTimeoutStrategy = IdleTimeoutStrategy;
    }

    public SessionConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionConfig(SessionConfig source) {
        if (source.SessionSource != null) {
            this.SessionSource = new String(source.SessionSource);
        }
        if (source.SessionName != null) {
            this.SessionName = new String(source.SessionName);
        }
        if (source.MaximumConcurrencySessionPerInstance != null) {
            this.MaximumConcurrencySessionPerInstance = new Long(source.MaximumConcurrencySessionPerInstance);
        }
        if (source.MaximumTTLInSeconds != null) {
            this.MaximumTTLInSeconds = new Long(source.MaximumTTLInSeconds);
        }
        if (source.MaximumIdleTimeInSeconds != null) {
            this.MaximumIdleTimeInSeconds = new Long(source.MaximumIdleTimeInSeconds);
        }
        if (source.SessionPath != null) {
            this.SessionPath = new String(source.SessionPath);
        }
        if (source.IdleTimeoutStrategy != null) {
            this.IdleTimeoutStrategy = new String(source.IdleTimeoutStrategy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SessionSource", this.SessionSource);
        this.setParamSimple(map, prefix + "SessionName", this.SessionName);
        this.setParamSimple(map, prefix + "MaximumConcurrencySessionPerInstance", this.MaximumConcurrencySessionPerInstance);
        this.setParamSimple(map, prefix + "MaximumTTLInSeconds", this.MaximumTTLInSeconds);
        this.setParamSimple(map, prefix + "MaximumIdleTimeInSeconds", this.MaximumIdleTimeInSeconds);
        this.setParamSimple(map, prefix + "SessionPath", this.SessionPath);
        this.setParamSimple(map, prefix + "IdleTimeoutStrategy", this.IdleTimeoutStrategy);

    }
}

