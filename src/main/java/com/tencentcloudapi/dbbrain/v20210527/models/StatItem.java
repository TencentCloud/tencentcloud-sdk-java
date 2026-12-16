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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class StatItem extends AbstractModel {

    /**
    * <p>用户名（按用户维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>主机地址（按主机维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>数据库名（按数据库维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DB")
    @Expose
    private String DB;

    /**
    * <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
    * <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Running")
    @Expose
    private Long Running;

    /**
    * <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeSum")
    @Expose
    private Long TimeSum;

    /**
    * <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeAvg")
    @Expose
    private Long TimeAvg;

    /**
     * Get <p>用户名（按用户维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return User <p>用户名（按用户维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>用户名（按用户维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param User <p>用户名（按用户维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>主机地址（按主机维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Host <p>主机地址（按主机维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>主机地址（按主机维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Host <p>主机地址（按主机维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>数据库名（按数据库维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DB <p>数据库名（按数据库维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDB() {
        return this.DB;
    }

    /**
     * Set <p>数据库名（按数据库维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DB <p>数据库名（按数据库维度统计时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDB(String DB) {
        this.DB = DB;
    }

    /**
     * Get <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Count <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Count <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    /**
     * Get <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Running <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getRunning() {
        return this.Running;
    }

    /**
     * Set <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Running <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRunning(Long Running) {
        this.Running = Running;
    }

    /**
     * Get <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeSum <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTimeSum() {
        return this.TimeSum;
    }

    /**
     * Set <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeSum <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeSum(Long TimeSum) {
        this.TimeSum = TimeSum;
    }

    /**
     * Get <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeAvg <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTimeAvg() {
        return this.TimeAvg;
    }

    /**
     * Set <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeAvg <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeAvg(Long TimeAvg) {
        this.TimeAvg = TimeAvg;
    }

    public StatItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StatItem(StatItem source) {
        if (source.User != null) {
            this.User = new String(source.User);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.DB != null) {
            this.DB = new String(source.DB);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
        if (source.Running != null) {
            this.Running = new Long(source.Running);
        }
        if (source.TimeSum != null) {
            this.TimeSum = new Long(source.TimeSum);
        }
        if (source.TimeAvg != null) {
            this.TimeAvg = new Long(source.TimeAvg);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "DB", this.DB);
        this.setParamSimple(map, prefix + "Count", this.Count);
        this.setParamSimple(map, prefix + "Running", this.Running);
        this.setParamSimple(map, prefix + "TimeSum", this.TimeSum);
        this.setParamSimple(map, prefix + "TimeAvg", this.TimeAvg);

    }
}

