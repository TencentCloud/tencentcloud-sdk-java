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

public class DescribePGRealtimeSettingsResponse extends AbstractModel {

    /**
    * <p>是否挂起。<b>全局生效</b>(所有节点):设为 true 时立即断开该全部在线 WebSocket 连接,拒绝新连接(HTTP 403 <code>Realtime was disabled for this tenant</code>),并禁用服务端广播 API。设为 false 恢复。任何 suspend 值的变化都会触发一次断连(客户端需重连)。</p><p>默认值：false</p>
    */
    @SerializedName("Suspend")
    @Expose
    private Boolean Suspend;

    /**
    * <p>仅允许 private 频道。设为 true 后,客户端无法 join 带 <code>public:</code> 前缀的频道(全部走 <code>private:</code> 前缀 + RLS 鉴权)。</p><p>默认值：false</p>
    */
    @SerializedName("PrivateOnly")
    @Expose
    private Boolean PrivateOnly;

    /**
    * <p>presence 总开关。设为 false 时客户端对频道的 presence join 请求被拒绝。</p><p>默认值：false</p>
    */
    @SerializedName("PresenceEnabled")
    @Expose
    private Boolean PresenceEnabled;

    /**
    * <p>最大并发用户数(按用户统计,同一用户多连接合并计数)。超限时新连接被拒。压测/生产口径可调(如 50000)。</p><p>默认值：200</p>
    */
    @SerializedName("MaxConcurrentUsers")
    @Expose
    private Long MaxConcurrentUsers;

    /**
    * <p>每秒最大事件数(所有客户端 broadcast 事件计数总和)。超限返回 <code>RealtimeSubscribeConflictError</code> / 429 限流。</p><p>默认值：100</p>
    */
    @SerializedName("MaxEventsPerSecond")
    @Expose
    private Long MaxEventsPerSecond;

    /**
    * <p>每秒最大 join 数。超限新 join 被限流。容量口径:按重连风暴规模预留(如 40000 在线 / 30s 重连 ≈ 1300/s,配 3000 = 2 倍余量)。</p><p>默认值：100</p>
    */
    @SerializedName("MaxJoinsPerSecond")
    @Expose
    private Long MaxJoinsPerSecond;

    /**
    * <p>每秒最大消息字节数(所有广播负载流量)。超限消息被拒。</p><p>默认值：100000</p>
    */
    @SerializedName("MaxBytesPerSecond")
    @Expose
    private Long MaxBytesPerSecond;

    /**
    * <p>单客户端最大频道数。超限时该客户端无法 join 更多频道。</p><p>默认值：100</p>
    */
    @SerializedName("MaxChannelsPerClient")
    @Expose
    private Long MaxChannelsPerClient;

    /**
    * <p>每秒最大 presence 事件数(所有客户端 track/untrack 计数总和)。超限 presence 变更被拒。</p><p>默认值：1000</p>
    */
    @SerializedName("MaxPresenceEventsPerSecond")
    @Expose
    private Long MaxPresenceEventsPerSecond;

    /**
    * <p>单条消息最大负载(KB)。超限消息被拒。</p><p>默认值：3000</p>
    */
    @SerializedName("MaxPayloadSizeInKB")
    @Expose
    private Long MaxPayloadSizeInKB;

    /**
    * <p>数据库连接池大小(供 RLS 鉴权查询使用)。每个客户端 join 需从池中借用一个连接执行鉴权查询,池满时 join 排队(表现为 join 延迟上升)。</p><p>默认值：1</p>
    */
    @SerializedName("ConnectionPool")
    @Expose
    private Long ConnectionPool;

    /**
    * <p>CDC(postgres_changes)专用数据库连接池大小,与广播/鉴权池隔离。影响 postgres_changes 订阅的读写与轮询吞吐。</p><p>默认值：1</p>
    */
    @SerializedName("PostgresChangesPool")
    @Expose
    private Long PostgresChangesPool;

    /**
    * <p>编辑更新时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p>
    */
    @SerializedName("UpdatedTime")
    @Expose
    private String UpdatedTime;

    /**
    * <p>创建时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>是否挂起。<b>全局生效</b>(所有节点):设为 true 时立即断开该全部在线 WebSocket 连接,拒绝新连接(HTTP 403 <code>Realtime was disabled for this tenant</code>),并禁用服务端广播 API。设为 false 恢复。任何 suspend 值的变化都会触发一次断连(客户端需重连)。</p><p>默认值：false</p> 
     * @return Suspend <p>是否挂起。<b>全局生效</b>(所有节点):设为 true 时立即断开该全部在线 WebSocket 连接,拒绝新连接(HTTP 403 <code>Realtime was disabled for this tenant</code>),并禁用服务端广播 API。设为 false 恢复。任何 suspend 值的变化都会触发一次断连(客户端需重连)。</p><p>默认值：false</p>
     */
    public Boolean getSuspend() {
        return this.Suspend;
    }

    /**
     * Set <p>是否挂起。<b>全局生效</b>(所有节点):设为 true 时立即断开该全部在线 WebSocket 连接,拒绝新连接(HTTP 403 <code>Realtime was disabled for this tenant</code>),并禁用服务端广播 API。设为 false 恢复。任何 suspend 值的变化都会触发一次断连(客户端需重连)。</p><p>默认值：false</p>
     * @param Suspend <p>是否挂起。<b>全局生效</b>(所有节点):设为 true 时立即断开该全部在线 WebSocket 连接,拒绝新连接(HTTP 403 <code>Realtime was disabled for this tenant</code>),并禁用服务端广播 API。设为 false 恢复。任何 suspend 值的变化都会触发一次断连(客户端需重连)。</p><p>默认值：false</p>
     */
    public void setSuspend(Boolean Suspend) {
        this.Suspend = Suspend;
    }

    /**
     * Get <p>仅允许 private 频道。设为 true 后,客户端无法 join 带 <code>public:</code> 前缀的频道(全部走 <code>private:</code> 前缀 + RLS 鉴权)。</p><p>默认值：false</p> 
     * @return PrivateOnly <p>仅允许 private 频道。设为 true 后,客户端无法 join 带 <code>public:</code> 前缀的频道(全部走 <code>private:</code> 前缀 + RLS 鉴权)。</p><p>默认值：false</p>
     */
    public Boolean getPrivateOnly() {
        return this.PrivateOnly;
    }

    /**
     * Set <p>仅允许 private 频道。设为 true 后,客户端无法 join 带 <code>public:</code> 前缀的频道(全部走 <code>private:</code> 前缀 + RLS 鉴权)。</p><p>默认值：false</p>
     * @param PrivateOnly <p>仅允许 private 频道。设为 true 后,客户端无法 join 带 <code>public:</code> 前缀的频道(全部走 <code>private:</code> 前缀 + RLS 鉴权)。</p><p>默认值：false</p>
     */
    public void setPrivateOnly(Boolean PrivateOnly) {
        this.PrivateOnly = PrivateOnly;
    }

    /**
     * Get <p>presence 总开关。设为 false 时客户端对频道的 presence join 请求被拒绝。</p><p>默认值：false</p> 
     * @return PresenceEnabled <p>presence 总开关。设为 false 时客户端对频道的 presence join 请求被拒绝。</p><p>默认值：false</p>
     */
    public Boolean getPresenceEnabled() {
        return this.PresenceEnabled;
    }

    /**
     * Set <p>presence 总开关。设为 false 时客户端对频道的 presence join 请求被拒绝。</p><p>默认值：false</p>
     * @param PresenceEnabled <p>presence 总开关。设为 false 时客户端对频道的 presence join 请求被拒绝。</p><p>默认值：false</p>
     */
    public void setPresenceEnabled(Boolean PresenceEnabled) {
        this.PresenceEnabled = PresenceEnabled;
    }

    /**
     * Get <p>最大并发用户数(按用户统计,同一用户多连接合并计数)。超限时新连接被拒。压测/生产口径可调(如 50000)。</p><p>默认值：200</p> 
     * @return MaxConcurrentUsers <p>最大并发用户数(按用户统计,同一用户多连接合并计数)。超限时新连接被拒。压测/生产口径可调(如 50000)。</p><p>默认值：200</p>
     */
    public Long getMaxConcurrentUsers() {
        return this.MaxConcurrentUsers;
    }

    /**
     * Set <p>最大并发用户数(按用户统计,同一用户多连接合并计数)。超限时新连接被拒。压测/生产口径可调(如 50000)。</p><p>默认值：200</p>
     * @param MaxConcurrentUsers <p>最大并发用户数(按用户统计,同一用户多连接合并计数)。超限时新连接被拒。压测/生产口径可调(如 50000)。</p><p>默认值：200</p>
     */
    public void setMaxConcurrentUsers(Long MaxConcurrentUsers) {
        this.MaxConcurrentUsers = MaxConcurrentUsers;
    }

    /**
     * Get <p>每秒最大事件数(所有客户端 broadcast 事件计数总和)。超限返回 <code>RealtimeSubscribeConflictError</code> / 429 限流。</p><p>默认值：100</p> 
     * @return MaxEventsPerSecond <p>每秒最大事件数(所有客户端 broadcast 事件计数总和)。超限返回 <code>RealtimeSubscribeConflictError</code> / 429 限流。</p><p>默认值：100</p>
     */
    public Long getMaxEventsPerSecond() {
        return this.MaxEventsPerSecond;
    }

    /**
     * Set <p>每秒最大事件数(所有客户端 broadcast 事件计数总和)。超限返回 <code>RealtimeSubscribeConflictError</code> / 429 限流。</p><p>默认值：100</p>
     * @param MaxEventsPerSecond <p>每秒最大事件数(所有客户端 broadcast 事件计数总和)。超限返回 <code>RealtimeSubscribeConflictError</code> / 429 限流。</p><p>默认值：100</p>
     */
    public void setMaxEventsPerSecond(Long MaxEventsPerSecond) {
        this.MaxEventsPerSecond = MaxEventsPerSecond;
    }

    /**
     * Get <p>每秒最大 join 数。超限新 join 被限流。容量口径:按重连风暴规模预留(如 40000 在线 / 30s 重连 ≈ 1300/s,配 3000 = 2 倍余量)。</p><p>默认值：100</p> 
     * @return MaxJoinsPerSecond <p>每秒最大 join 数。超限新 join 被限流。容量口径:按重连风暴规模预留(如 40000 在线 / 30s 重连 ≈ 1300/s,配 3000 = 2 倍余量)。</p><p>默认值：100</p>
     */
    public Long getMaxJoinsPerSecond() {
        return this.MaxJoinsPerSecond;
    }

    /**
     * Set <p>每秒最大 join 数。超限新 join 被限流。容量口径:按重连风暴规模预留(如 40000 在线 / 30s 重连 ≈ 1300/s,配 3000 = 2 倍余量)。</p><p>默认值：100</p>
     * @param MaxJoinsPerSecond <p>每秒最大 join 数。超限新 join 被限流。容量口径:按重连风暴规模预留(如 40000 在线 / 30s 重连 ≈ 1300/s,配 3000 = 2 倍余量)。</p><p>默认值：100</p>
     */
    public void setMaxJoinsPerSecond(Long MaxJoinsPerSecond) {
        this.MaxJoinsPerSecond = MaxJoinsPerSecond;
    }

    /**
     * Get <p>每秒最大消息字节数(所有广播负载流量)。超限消息被拒。</p><p>默认值：100000</p> 
     * @return MaxBytesPerSecond <p>每秒最大消息字节数(所有广播负载流量)。超限消息被拒。</p><p>默认值：100000</p>
     */
    public Long getMaxBytesPerSecond() {
        return this.MaxBytesPerSecond;
    }

    /**
     * Set <p>每秒最大消息字节数(所有广播负载流量)。超限消息被拒。</p><p>默认值：100000</p>
     * @param MaxBytesPerSecond <p>每秒最大消息字节数(所有广播负载流量)。超限消息被拒。</p><p>默认值：100000</p>
     */
    public void setMaxBytesPerSecond(Long MaxBytesPerSecond) {
        this.MaxBytesPerSecond = MaxBytesPerSecond;
    }

    /**
     * Get <p>单客户端最大频道数。超限时该客户端无法 join 更多频道。</p><p>默认值：100</p> 
     * @return MaxChannelsPerClient <p>单客户端最大频道数。超限时该客户端无法 join 更多频道。</p><p>默认值：100</p>
     */
    public Long getMaxChannelsPerClient() {
        return this.MaxChannelsPerClient;
    }

    /**
     * Set <p>单客户端最大频道数。超限时该客户端无法 join 更多频道。</p><p>默认值：100</p>
     * @param MaxChannelsPerClient <p>单客户端最大频道数。超限时该客户端无法 join 更多频道。</p><p>默认值：100</p>
     */
    public void setMaxChannelsPerClient(Long MaxChannelsPerClient) {
        this.MaxChannelsPerClient = MaxChannelsPerClient;
    }

    /**
     * Get <p>每秒最大 presence 事件数(所有客户端 track/untrack 计数总和)。超限 presence 变更被拒。</p><p>默认值：1000</p> 
     * @return MaxPresenceEventsPerSecond <p>每秒最大 presence 事件数(所有客户端 track/untrack 计数总和)。超限 presence 变更被拒。</p><p>默认值：1000</p>
     */
    public Long getMaxPresenceEventsPerSecond() {
        return this.MaxPresenceEventsPerSecond;
    }

    /**
     * Set <p>每秒最大 presence 事件数(所有客户端 track/untrack 计数总和)。超限 presence 变更被拒。</p><p>默认值：1000</p>
     * @param MaxPresenceEventsPerSecond <p>每秒最大 presence 事件数(所有客户端 track/untrack 计数总和)。超限 presence 变更被拒。</p><p>默认值：1000</p>
     */
    public void setMaxPresenceEventsPerSecond(Long MaxPresenceEventsPerSecond) {
        this.MaxPresenceEventsPerSecond = MaxPresenceEventsPerSecond;
    }

    /**
     * Get <p>单条消息最大负载(KB)。超限消息被拒。</p><p>默认值：3000</p> 
     * @return MaxPayloadSizeInKB <p>单条消息最大负载(KB)。超限消息被拒。</p><p>默认值：3000</p>
     */
    public Long getMaxPayloadSizeInKB() {
        return this.MaxPayloadSizeInKB;
    }

    /**
     * Set <p>单条消息最大负载(KB)。超限消息被拒。</p><p>默认值：3000</p>
     * @param MaxPayloadSizeInKB <p>单条消息最大负载(KB)。超限消息被拒。</p><p>默认值：3000</p>
     */
    public void setMaxPayloadSizeInKB(Long MaxPayloadSizeInKB) {
        this.MaxPayloadSizeInKB = MaxPayloadSizeInKB;
    }

    /**
     * Get <p>数据库连接池大小(供 RLS 鉴权查询使用)。每个客户端 join 需从池中借用一个连接执行鉴权查询,池满时 join 排队(表现为 join 延迟上升)。</p><p>默认值：1</p> 
     * @return ConnectionPool <p>数据库连接池大小(供 RLS 鉴权查询使用)。每个客户端 join 需从池中借用一个连接执行鉴权查询,池满时 join 排队(表现为 join 延迟上升)。</p><p>默认值：1</p>
     */
    public Long getConnectionPool() {
        return this.ConnectionPool;
    }

    /**
     * Set <p>数据库连接池大小(供 RLS 鉴权查询使用)。每个客户端 join 需从池中借用一个连接执行鉴权查询,池满时 join 排队(表现为 join 延迟上升)。</p><p>默认值：1</p>
     * @param ConnectionPool <p>数据库连接池大小(供 RLS 鉴权查询使用)。每个客户端 join 需从池中借用一个连接执行鉴权查询,池满时 join 排队(表现为 join 延迟上升)。</p><p>默认值：1</p>
     */
    public void setConnectionPool(Long ConnectionPool) {
        this.ConnectionPool = ConnectionPool;
    }

    /**
     * Get <p>CDC(postgres_changes)专用数据库连接池大小,与广播/鉴权池隔离。影响 postgres_changes 订阅的读写与轮询吞吐。</p><p>默认值：1</p> 
     * @return PostgresChangesPool <p>CDC(postgres_changes)专用数据库连接池大小,与广播/鉴权池隔离。影响 postgres_changes 订阅的读写与轮询吞吐。</p><p>默认值：1</p>
     */
    public Long getPostgresChangesPool() {
        return this.PostgresChangesPool;
    }

    /**
     * Set <p>CDC(postgres_changes)专用数据库连接池大小,与广播/鉴权池隔离。影响 postgres_changes 订阅的读写与轮询吞吐。</p><p>默认值：1</p>
     * @param PostgresChangesPool <p>CDC(postgres_changes)专用数据库连接池大小,与广播/鉴权池隔离。影响 postgres_changes 订阅的读写与轮询吞吐。</p><p>默认值：1</p>
     */
    public void setPostgresChangesPool(Long PostgresChangesPool) {
        this.PostgresChangesPool = PostgresChangesPool;
    }

    /**
     * Get <p>编辑更新时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p> 
     * @return UpdatedTime <p>编辑更新时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p>
     */
    public String getUpdatedTime() {
        return this.UpdatedTime;
    }

    /**
     * Set <p>编辑更新时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p>
     * @param UpdatedTime <p>编辑更新时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p>
     */
    public void setUpdatedTime(String UpdatedTime) {
        this.UpdatedTime = UpdatedTime;
    }

    /**
     * Get <p>创建时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p> 
     * @return CreatedTime <p>创建时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p>
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>创建时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p>
     * @param CreatedTime <p>创建时间</p><p>参数格式：ISO8601 格式，格式 格式  YYYY-MM-DDTHH:mm:ssZ</p>
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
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

    public DescribePGRealtimeSettingsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribePGRealtimeSettingsResponse(DescribePGRealtimeSettingsResponse source) {
        if (source.Suspend != null) {
            this.Suspend = new Boolean(source.Suspend);
        }
        if (source.PrivateOnly != null) {
            this.PrivateOnly = new Boolean(source.PrivateOnly);
        }
        if (source.PresenceEnabled != null) {
            this.PresenceEnabled = new Boolean(source.PresenceEnabled);
        }
        if (source.MaxConcurrentUsers != null) {
            this.MaxConcurrentUsers = new Long(source.MaxConcurrentUsers);
        }
        if (source.MaxEventsPerSecond != null) {
            this.MaxEventsPerSecond = new Long(source.MaxEventsPerSecond);
        }
        if (source.MaxJoinsPerSecond != null) {
            this.MaxJoinsPerSecond = new Long(source.MaxJoinsPerSecond);
        }
        if (source.MaxBytesPerSecond != null) {
            this.MaxBytesPerSecond = new Long(source.MaxBytesPerSecond);
        }
        if (source.MaxChannelsPerClient != null) {
            this.MaxChannelsPerClient = new Long(source.MaxChannelsPerClient);
        }
        if (source.MaxPresenceEventsPerSecond != null) {
            this.MaxPresenceEventsPerSecond = new Long(source.MaxPresenceEventsPerSecond);
        }
        if (source.MaxPayloadSizeInKB != null) {
            this.MaxPayloadSizeInKB = new Long(source.MaxPayloadSizeInKB);
        }
        if (source.ConnectionPool != null) {
            this.ConnectionPool = new Long(source.ConnectionPool);
        }
        if (source.PostgresChangesPool != null) {
            this.PostgresChangesPool = new Long(source.PostgresChangesPool);
        }
        if (source.UpdatedTime != null) {
            this.UpdatedTime = new String(source.UpdatedTime);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Suspend", this.Suspend);
        this.setParamSimple(map, prefix + "PrivateOnly", this.PrivateOnly);
        this.setParamSimple(map, prefix + "PresenceEnabled", this.PresenceEnabled);
        this.setParamSimple(map, prefix + "MaxConcurrentUsers", this.MaxConcurrentUsers);
        this.setParamSimple(map, prefix + "MaxEventsPerSecond", this.MaxEventsPerSecond);
        this.setParamSimple(map, prefix + "MaxJoinsPerSecond", this.MaxJoinsPerSecond);
        this.setParamSimple(map, prefix + "MaxBytesPerSecond", this.MaxBytesPerSecond);
        this.setParamSimple(map, prefix + "MaxChannelsPerClient", this.MaxChannelsPerClient);
        this.setParamSimple(map, prefix + "MaxPresenceEventsPerSecond", this.MaxPresenceEventsPerSecond);
        this.setParamSimple(map, prefix + "MaxPayloadSizeInKB", this.MaxPayloadSizeInKB);
        this.setParamSimple(map, prefix + "ConnectionPool", this.ConnectionPool);
        this.setParamSimple(map, prefix + "PostgresChangesPool", this.PostgresChangesPool);
        this.setParamSimple(map, prefix + "UpdatedTime", this.UpdatedTime);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

