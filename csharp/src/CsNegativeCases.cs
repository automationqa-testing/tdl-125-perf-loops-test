using System.Collections.Generic;

namespace Demo
{
    // NEGATIVE: none of these may report cs-triple-for (two loops deep, or a single foreach).
    public class CsNegativeCases
    {
        public int TwoDeep(int n)
        {
            int total = 0;
            for (int i = 0; i < n; i++)
            {
                for (int j = 0; j < n; j++)
                {
                    total += i * j;
                }
            }
            return total;
        }

        public int ForEachOnly(List<int> values)
        {
            int total = 0;
            foreach (var v in values)
            {
                total += v;
            }
            return total;
        }
    }
}
