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

public class InstanceConcurrencyConfig extends AbstractModel {

    /**
    * <p>是否开启智能动态并发</p>
    */
    @SerializedName("DynamicEnabled")
    @Expose
    private String DynamicEnabled;

    /**
    * <p>单实例并发数最大值</p>
    */
    @SerializedName("MaxConcurrency")
    @Expose
    private Long MaxConcurrency;

    /**
    * <p>安全隔离开关</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceIsolationEnabled")
    @Expose
    private String InstanceIsolationEnabled;

    /**
    * <p>基于会话：Session-Based ， 或者基于请求：Request-Based，二选一</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>动态并发参数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MixNodeConfig")
    @Expose
    private MixNodeConfig [] MixNodeConfig;

    /**
    * <p>会话配置参数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SessionConfig")
    @Expose
    private SessionConfig SessionConfig;

    /**
     * Get <p>是否开启智能动态并发</p> 
     * @return DynamicEnabled <p>是否开启智能动态并发</p>
     */
    public String getDynamicEnabled() {
        return this.DynamicEnabled;
    }

    /**
     * Set <p>是否开启智能动态并发</p>
     * @param DynamicEnabled <p>是否开启智能动态并发</p>
     */
    public void setDynamicEnabled(String DynamicEnabled) {
        this.DynamicEnabled = DynamicEnabled;
    }

    /**
     * Get <p>单实例并发数最大值</p> 
     * @return MaxConcurrency <p>单实例并发数最大值</p>
     */
    public Long getMaxConcurrency() {
        return this.MaxConcurrency;
    }

    /**
     * Set <p>单实例并发数最大值</p>
     * @param MaxConcurrency <p>单实例并发数最大值</p>
     */
    public void setMaxConcurrency(Long MaxConcurrency) {
        this.MaxConcurrency = MaxConcurrency;
    }

    /**
     * Get <p>安全隔离开关</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceIsolationEnabled <p>安全隔离开关</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInstanceIsolationEnabled() {
        return this.InstanceIsolationEnabled;
    }

    /**
     * Set <p>安全隔离开关</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceIsolationEnabled <p>安全隔离开关</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceIsolationEnabled(String InstanceIsolationEnabled) {
        this.InstanceIsolationEnabled = InstanceIsolationEnabled;
    }

    /**
     * Get <p>基于会话：Session-Based ， 或者基于请求：Request-Based，二选一</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Type <p>基于会话：Session-Based ， 或者基于请求：Request-Based，二选一</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>基于会话：Session-Based ， 或者基于请求：Request-Based，二选一</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Type <p>基于会话：Session-Based ， 或者基于请求：Request-Based，二选一</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>动态并发参数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MixNodeConfig <p>动态并发参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MixNodeConfig [] getMixNodeConfig() {
        return this.MixNodeConfig;
    }

    /**
     * Set <p>动态并发参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MixNodeConfig <p>动态并发参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMixNodeConfig(MixNodeConfig [] MixNodeConfig) {
        this.MixNodeConfig = MixNodeConfig;
    }

    /**
     * Get <p>会话配置参数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SessionConfig <p>会话配置参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionConfig getSessionConfig() {
        return this.SessionConfig;
    }

    /**
     * Set <p>会话配置参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SessionConfig <p>会话配置参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSessionConfig(SessionConfig SessionConfig) {
        this.SessionConfig = SessionConfig;
    }

    public InstanceConcurrencyConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InstanceConcurrencyConfig(InstanceConcurrencyConfig source) {
        if (source.DynamicEnabled != null) {
            this.DynamicEnabled = new String(source.DynamicEnabled);
        }
        if (source.MaxConcurrency != null) {
            this.MaxConcurrency = new Long(source.MaxConcurrency);
        }
        if (source.InstanceIsolationEnabled != null) {
            this.InstanceIsolationEnabled = new String(source.InstanceIsolationEnabled);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.MixNodeConfig != null) {
            this.MixNodeConfig = new MixNodeConfig[source.MixNodeConfig.length];
            for (int i = 0; i < source.MixNodeConfig.length; i++) {
                this.MixNodeConfig[i] = new MixNodeConfig(source.MixNodeConfig[i]);
            }
        }
        if (source.SessionConfig != null) {
            this.SessionConfig = new SessionConfig(source.SessionConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DynamicEnabled", this.DynamicEnabled);
        this.setParamSimple(map, prefix + "MaxConcurrency", this.MaxConcurrency);
        this.setParamSimple(map, prefix + "InstanceIsolationEnabled", this.InstanceIsolationEnabled);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamArrayObj(map, prefix + "MixNodeConfig.", this.MixNodeConfig);
        this.setParamObj(map, prefix + "SessionConfig.", this.SessionConfig);

    }
}

