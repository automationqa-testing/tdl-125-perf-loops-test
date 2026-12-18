using System.Collections.Generic;

namespace Demo
{
    // POSITIVE: list growth inside nested loops. Expect cs-list-add-nested-loop.
    public class CsListAddNested
    {
        public List<int> Build(int n)
        {
            var result = new List<int>();
            for (int i = 0; i < n; i++)
            {
                for (int j = 0; j < n; j++)
                {
                    result.Add(i * j);
                }
            }
            return result;
        }
    }
}
